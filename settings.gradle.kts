rootProject.name = "MobBuckets"

// Shared code, one adapter per group of Minecraft versions that behave differently, and the
// Dialog setup screens. The root project packs them into the one jar that ships.
include("common", "adapter-v1_21", "adapter-v26_3", "adapter-v26_4", "dialog")
