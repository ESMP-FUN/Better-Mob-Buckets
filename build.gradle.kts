import org.gradle.api.attributes.java.TargetJvmVersion
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinJvmProjectExtension
import proguard.gradle.ProGuardTask

buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        // 7.9.1+ reads Java 25 class files (the Paper 26.x API).
        classpath("com.guardsquare:proguard-gradle:7.10.0")
        classpath("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.20")
    }
    configurations.classpath {
        resolutionStrategy.force("org.jetbrains.kotlin:kotlin-metadata-jvm:2.4.20")
    }
}

plugins {
    kotlin("jvm") version "2.4.20"
    id("com.gradleup.shadow") version "9.6.1"
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "com.esmpfun"
version = "0.2.4"

// ============================================================================
// One jar for every supported Minecraft version (1.21 and newer):
//   ./gradlew build     build/libs/MobBuckets-<version>.jar
//
// Each subproject compiles against its own Paper API. common holds everything
// that is the same everywhere and is held to the oldest API, so nothing newer
// sneaks in. At startup ServerAdapters picks the newest adapter that fits.
// ============================================================================
val paper121 = "1.21.1-R0.1-SNAPSHOT"
val paper263 = "26.3.build.249-stable"
// TODO(26.4): no Paper 26.4 API is published yet. Point this at it once it is.
val paper264 = (findProperty("paper264Api") as String?) ?: paper263

val paperApi = mapOf(
    ":common" to paper121,
    ":adapter-v1_21" to paper121,
    // The oldest API with Dialog screens (1.21.6+); older servers get the chat tour.
    ":dialog" to "1.21.7-R0.1-SNAPSHOT",
    ":adapter-v26_3" to paper263,
    ":adapter-v26_4" to paper264,
)

allprojects {
    repositories {
        mavenCentral()
        maven("https://repo.papermc.io/repository/maven-public/")
        maven("https://repo.extendedclip.com/releases/") {
            content { includeGroup("me.clip") }
        }
        // Advanced Player Metrics' API: ./gradlew :apm-api:publishToMavenLocal in ../AdvancedPlayerMetrics.
        mavenLocal {
            content { includeModule("io.github.darkstarworks", "apm-api") }
        }
    }

    apply(plugin = "org.jetbrains.kotlin.jvm")

    // JDK 25 compiles everything (Paper 26.x publishes Java 25 jars only, and Gradle 9
    // enforces the attribute); the output stays Java 21 so 1.21 servers can load it.
    configure<KotlinJvmProjectExtension> {
        jvmToolchain(25)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_21)
            freeCompilerArgs.add("-Xjdk-release=21")
        }
    }
    tasks.withType<JavaCompile>().configureEach { options.release.set(21) }
    configurations.matching { it.isCanBeResolved }.configureEach {
        attributes { attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 25) }
    }
}

subprojects {
    dependencies {
        "compileOnly"("io.papermc.paper:paper-api:${paperApi.getValue(path)}")
        if (path != ":common") "compileOnly"(project(":common"))
    }
}

project(":common") {
    dependencies {
        "compileOnly"("io.github.darkstarworks:apm-api:0.2.0")
        "compileOnly"("me.clip:placeholderapi:2.12.3")
    }
}

// Tests of code run in common (they reach its internal parts), tests of the bundled files in the root.
listOf(rootProject, project(":common")).forEach { p ->
    p.dependencies {
        "testImplementation"("org.junit.jupiter:junit-jupiter:6.1.3")
        "testRuntimeOnly"("org.junit.platform:junit-platform-launcher")
        "testImplementation"(kotlin("test"))
        "testImplementation"("io.papermc.paper:paper-api:$paper121")
    }
    p.tasks.withType<Test>().configureEach { useJUnitPlatform() }
}

val proguardLibraries: Configuration = configurations.create("proguardLibraries")

dependencies {
    implementation(project(":common"))
    implementation(project(":adapter-v1_21"))
    implementation(project(":adapter-v26_3"))
    implementation(project(":adapter-v26_4"))
    implementation(project(":dialog"))
    implementation(kotlin("stdlib"))

    proguardLibraries("io.papermc.paper:paper-api:$paper263")
    proguardLibraries("io.github.darkstarworks:apm-api:0.2.0")
    proguardLibraries("me.clip:placeholderapi:2.12.3") { isTransitive = false }
}

tasks.processResources {
    val props = mapOf("version" to version)
    inputs.properties(props)
    filteringCharset = "UTF-8"
    filesMatching("plugin.yml") { expand(props) }
}

tasks.jar { enabled = false }

// The full jar before shrinking; only an input for proguardJar.
tasks.shadowJar {
    archiveClassifier.set("full")
    destinationDirectory.set(layout.buildDirectory.dir("shadow"))
    from("SOURCE-AVAILABLE.txt")
    exclude("META-INF/maven/**", "META-INF/versions/**", "module-info.class", "META-INF/*.kotlin_module")
}

val shippedJar = layout.buildDirectory.file("libs/${rootProject.name}-$version.jar")

val proguardJar = tasks.register<ProGuardTask>("proguardJar") {
    dependsOn(tasks.shadowJar)
    injars(tasks.shadowJar.flatMap { it.archiveFile })
    outjars(shippedJar)
    configuration("proguard-rules.pro")

    // JDK 21's modules: the oldest Java the jar runs on, and JDK 25 ships without jmods.
    val jmods = javaToolchains.launcherFor { languageVersion.set(JavaLanguageVersion.of(21)) }
        .map { it.metadata.installationPath.dir("jmods") }
    listOf("java.base", "java.logging").forEach { m -> libraryjars(jmods.map { it.file("$m.jmod") }) }
    libraryjars(proguardLibraries)
}

tasks.assemble { dependsOn(proguardJar) }

runPaper {
    disablePluginJarDetection()
}

tasks.runServer {
    dependsOn(proguardJar)
    // ./gradlew runServer -PrunMc=1.21.1 boots the same jar on another version.
    val mc = (findProperty("runMc") as String?) ?: "26.3"
    minecraftVersion(mc)
    // 1.21 servers run on Java 21, 26.x on Java 25.
    javaLauncher.set(javaToolchains.launcherFor {
        languageVersion.set(JavaLanguageVersion.of(if (mc.startsWith("1.")) 21 else 25))
    })
    pluginJars(shippedJar)
    // Runs in the shared test server for this version, see ../test-servers/README.md.
    runDirectory.set(file("../test-servers/paper-$mc"))
    jvmArgs("-DbundlerRepoDir=${file("../test-servers/shared").path}", "-Xms256M", "-Xmx1G")
}
