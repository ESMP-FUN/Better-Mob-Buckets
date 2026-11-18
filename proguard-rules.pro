# =============================================================================
# Mob Buckets ProGuard configuration
# Shrink and optimize only. Names stay as they are, so error reports stay
# readable and no mapping file is needed.
# =============================================================================
-dontobfuscate
-optimizations !class/merging/*

# Plugin entry point, named in plugin.yml.
-keep class com.esmpfun.mobbuckets.MobBucketsPlugin { public *; }

# Events other plugins listen to.
-keep class com.esmpfun.mobbuckets.api.** { *; }

# Adapters and the Dialog setup screens are created by name only (ServerAdapters,
# SetupCommand), so nothing else would keep them.
-keep class * implements com.esmpfun.mobbuckets.adapter.ServerAdapter { public <init>(); }
-keep class com.esmpfun.mobbuckets.setup.dialog.SetupTourDialog {
    public <init>(com.esmpfun.mobbuckets.MobBucketsPlugin, com.esmpfun.mobbuckets.setup.SetupController);
}

# Bukkit finds event handlers by reflection.
-keepclassmembers class * implements org.bukkit.event.Listener {
    @org.bukkit.event.EventHandler <methods>;
}

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

-keepattributes Exceptions, InnerClasses, Signature, EnclosingMethod, *Annotation*, SourceFile, LineNumberTable

# The server provides these.
-dontwarn org.bukkit.**
-dontwarn io.papermc.**
-dontwarn com.destroystokyo.**
-dontwarn net.kyori.**
-dontwarn net.md_5.**
-dontwarn me.clip.**
-dontwarn io.github.darkstarworks.**
-dontwarn org.jetbrains.annotations.**
-dontwarn org.jspecify.**
-dontwarn kotlin.**
-dontnote kotlin.**
-dontnote org.bukkit.**
-dontnote io.papermc.**
-dontnote jdk.internal.**
