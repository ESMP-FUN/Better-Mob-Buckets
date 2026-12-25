# Changelog

All notable changes to Mob Buckets are documented in this file.
The format follows [Common Changelog](https://common-changelog.org/) (with an Unreleased section) and [Semantic Versioning](https://semver.org/).

## [Unreleased]

### Added
- Ship one jar for Minecraft 1.21.1 and every newer version, up to 26.4.1.
- Support Minecraft 26.4, with frostbites that can be caught using a bucket crafted from ice balls.
- Add `/mobbuckets setup`, a tour of the main settings with buttons, and a join hint for admins that `setup.reminder` turns off.

### Fixed
- Keep the bucket full when a monster is let out on Peaceful, where the game would remove it at once.
- Keep the bucket recipes after the game's own `/minecraft:reload`.
- Stop a reload on 26.3 from resending the recipe book to every player once per recipe.
- Widen the setup window text and shorten the claims button shown when GriefPrevention is missing.

## [0.2.4] - 2026-10-31

### Fixed
- Stop `/mobbuckets reload` from freezing the server for about 15 seconds while players are online.

## [0.2.3] - 2026-10-19

### Added
- Show each mob peeking out of its bucket when your resource pack has the pictures (`look.pictures`, needs Minecraft 1.21.4 or newer).

### Fixed
- Say whether a caught mooshroom is red or brown.

## [0.2.2] - 2026-10-18

### Fixed
- Make mob buckets catch mobs again on Minecraft 26.3.

## [0.2.1] - 2026-10-17

### Added
- Add a `debug` setting that shows in the console what happens when someone uses a mob bucket and which plugin blocked it.

## [0.2.0] - 2026-10-17

### Changed
- Let bucket ingredients go anywhere in the crafting grid and in stacks, with shift-click crafting as many as you can afford.

### Added
- Show catches, misses, and releases in `/stats` when Advanced Player Metrics is installed.
- Add PlaceholderAPI placeholders for caught, missed, and released mobs, the catch rate, and the catch chances.
- Add `catching.spawner-mobs` to stop players from catching mobs that came out of a spawner.
- Add events so other plugins can block, change, or count catches and releases.

## [0.1.0] - 2026-10-17

*First release.*

### Added
- Craft a bucket for any of over 70 mobs, catch the mob with a right-click, and let it out by right-clicking a block.
- Brew a fresh bucket with redstone to raise its catch chance from 50% to 75%.
- Ask for a dearer recipe for dangerous mobs, and keep bosses and a few others uncatchable.
- Let only owners catch their pets, and respect GriefPrevention claims and mobs from other plugins.
- Add `/mobbuckets recipe`, `/mobbuckets give`, and `/mobbuckets reload`.
