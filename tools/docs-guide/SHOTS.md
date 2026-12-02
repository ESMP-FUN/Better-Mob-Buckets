# Docs pictures

Taken on Paper 26.3 with the hidden test client (../test-servers/test-client):
1280x800, GUI scale 2, render distance 2, max FPS 15, English, survival mode.
Server: `tools/docs-guide/install.sh`, then
`../test-servers/start.sh profiles/mobbuckets-docs-26.3 ../MobBuckets/build/libs/MobBuckets-<version>.jar`.
Raw grabs are kept in that profile's `grabs/` folder; `crops.py` cuts them.

## The stage

After the first start, from the console: `gamerule spawn_mobs false`,
`gamerule advance_time false`, `gamerule advance_weather false`,
`gamerule log_admin_commands false`, `time set 6000`, `op BSTester`.
A flat lawn at 84..116, 84..116 (grass at y 98, air above). The player stands at
about 100.2 99 94.1 and the mob at 100.5 99 96.5 (entity reach is 3 blocks).
Mobs are summoned with `NoAI:1b` and `Rotation:[180f,0f]` so they face the camera.
Aim with `tp BSTester x y z yaw pitch` (numbers, not `facing`), and move the
pointer to the middle of the screen first.
For the catch and miss pictures `catching.chance` is set to 100 and 0 in
config.yml with `/mobbuckets reload`, then back to 50.

## Shots

| Raw grab | Picture | What it shows |
| --- | --- | --- |
| 01-join | setup-reminder.png | The tour hint in chat on an operator's first join |
| 02-step1 | tour-chance.png | Tour question 1, the catch chance |
| 04-step3 | tour-strengthening.png | Tour question 3, an on and off question |
| 09-step8 | tour-claims.png | Tour question 8 without GriefPrevention: the Needs GriefPrevention button (`/mobbuckets setup pause 7`, then `setup continue`) |
| 11-finish | tour-finish.png | Setup complete window |
| 12-recipe | command-recipe.png | `/mobbuckets recipe cow` and `recipe blaze` in chat |
| 17-craft | crafting-cow-bucket.png | A crafting table with the cow bucket items spread out, hovering the result |
| 18-before | catch-before.png | A cow in front of the player holding a Cow Bucket |
| 19-caught | catch-success.png | Right after the catch: slime bits and the chat line |
| 21-missed | catch-missed.png | The miss line in chat (chance 0) |
| 22-refusals | catch-refused.png | Four refusals in chat: cow bucket on a pig, on a silverfish, wolf bucket on someone else's wolf (`Owner:[I;1,2,3,4]`), cow on a lead (`leash:{UUID:...}` of the player) |
| 20-released | release-cow.png | The cow let out, facing the player, plain bucket in hand |
| 29-noroom | release-no-room.png | Horse bucket clicked under a stone block one block up |
| 24-vtooltip | bucket-villager-tooltip.png | Inventory, hovering a Bucket of Villager (named Gerald, farmer level 3) |
| 28-brewing | brewing-stand.png | Brewing stand with a cow bucket (shift-clicked in), redstone and blaze powder, mid-brew |
| 27-brew3 | bucket-strengthened-tooltip.png | The strengthened bucket in the stand, hovered: 75% (powered up) |
| 30-hero | hero.png | A horse just let out, with a cow, chicken, villager and pink sheep around |

Afterwards: `oxipng -o 4 --strip safe docs/.gitbook/assets/*.png`.
