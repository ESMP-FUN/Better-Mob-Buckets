# Changelog

All notable changes to Mob Buckets are documented here.
Format follows [Keep a Changelog](https://keepachangelog.com/en/1.0.0/).
Versioning follows [Semantic Versioning](https://semver.org/).

## [Unreleased]
### Added
- **One file for every version.** A single `MobBuckets-<version>.jar` now runs on Minecraft 1.21.1 and every newer version, so there is no more picking between three files.
- **Setup tour.** `/mobbuckets setup` walks admins through the main settings one question at a time, with buttons (a menu on 1.21.6 and newer, clickable chat before that). Every choice works straight away. Admins get a short hint about it when they join, which `setup.reminder` in config.yml turns off.
- **Supports Minecraft 26.4.** Frostbites can be caught, with a bucket crafted from ice balls; older versions skip them. On 26.4 the game wraps long tooltip lines by itself, so bucket text now keeps the line breaks it was written with.
- **Supports Minecraft 26.4.1.**

### Fixed
- **The setup window cut off the claims button.** Without GriefPrevention the greyed-out button now reads "Needs GriefPrevention" instead of a cut-off sentence. The text is in messages.yml as `setup.needs-plugin-button`, added for you on the next start.
- **The setup window's explanations were narrow.** They now use a wider line, so each one takes two or three lines instead of five.
- **Reloading on 26.3 resent the recipe book once per recipe.** On 26.3 the recipes and brewing recipes now go in at once, so a reload or a setup tour choice no longer reloads every online player's advancements dozens of times.
- **Mob Buckets recipes survive the game's own `/minecraft:reload`.** It threw the bucket recipes away until the next restart, and `/mobbuckets reload` did not bring them back.
- **A monster is no longer lost when you let it out on Peaceful.** The game removes monsters at once on that difficulty, so the bucket now stays full and says the mob can't be let out there.

## [0.2.4] - 2026-10-31
### Fixed
- **`/mobbuckets reload` no longer freezes the server.** Adding the crafting recipes again made the server reload every online player's advancements once per recipe, about 15 seconds with players on. A reload that leaves the recipes' ingredients alone now keeps them, and a crafted bucket always shows the current chances and text.

## [0.2.3] - 2026-10-19
### Added
- **Bucket pictures.** With a resource pack that has a picture for each mob, every mob bucket shows the mob peeking out of it. Set where the pictures are with the new `look.pictures` setting in config.yml. It is off by default, and needs Minecraft 1.21.4 or newer.

### Fixed
- **A bucket with a mooshroom in it now says whether it is red or brown.**

## [0.2.2] - 2026-10-18
### Fixed
- **Mob buckets did nothing on Minecraft 26.3.** Right-clicking a mob with a mob bucket caught nothing and showed no message, and the debug setting stayed silent too. Catching and the debug trace work again.

## [0.2.1] - 2026-10-17
### Added
- **Debug setting.** `debug: true` in `config.yml` shows in the console, step by step, what happens when someone right-clicks a mob with a mob bucket, and which other plugins blocked it.

## [0.2.0] - 2026-10-17
### Added
- **Easy crafting.** Ingredients can go anywhere in the crafting grid and in stacks: a bucket, a stack of slime balls and a stack of the mob item is enough. Shift-click crafts as many as you can afford.
- **Stats.** With Advanced Player Metrics installed, catches, misses and releases show in `/stats` and on its leaderboards.
- **Placeholders** for PlaceholderAPI: caught, missed, released, catch rate and the catch chances.
- **Spawner mobs setting.** `catching.spawner-mobs: false` stops players catching mobs that came out of a spawner.
- **Events for other plugins** before and after catching and letting out a mob, so they can block a catch, change its chance, or count it for quests.

## [0.1.0] - 2026-10-17
### Added
- **Mob buckets.** Craft a bucket for a mob from an empty bucket, 3 slime balls and 3 of that mob's item, catch the mob with a right-click (50% chance), and let it out by right-clicking a block. Over 70 mobs, each with its own recipe item.
- **Strengthening.** Brew a fresh mob bucket with redstone to raise its chance to 75%.
- **Dangerous mobs** need a dearer recipe with slime blocks and chains. Bosses and a few others can't be caught.
- **Fair play.** Only owners catch their pets, GriefPrevention claims are respected, and mobs from other plugins can't be caught.
- `/mobbuckets recipe`, `/mobbuckets give` and `/mobbuckets reload`.
