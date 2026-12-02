"""Cuts the full grabs (1280x800, GUI scale 2) into the pictures the docs use.
  python3 tools/docs-guide/crops.py RAW_FOLDER
RAW_FOLDER holds the full grabs named as in SHOTS.md; the results go to docs/.gitbook/assets/."""
import os, sys
from PIL import Image

STEP = (240, 0, 1040, 560)
CROPS = {
    # name: (raw grab, box or None for the whole picture)
    'hero.png': ('30-hero', (0, 0, 1280, 690)),
    'setup-reminder.png': ('01-join', (0, 645, 664, 719)),
    'tour-chance.png': ('02-step1', STEP),
    'tour-strengthening.png': ('04-step3', STEP),
    'tour-claims.png': ('09-step8', STEP),
    'tour-finish.png': ('11-finish', (240, 0, 1040, 800)),
    'command-recipe.png': ('12-recipe', (0, 592, 664, 719)),
    'crafting-cow-bucket.png': ('17-craft', (460, 230, 1120, 570)),
    'catch-before.png': ('18-before', None),
    'catch-success.png': ('19-caught', None),
    'catch-missed.png': ('21-missed', (0, 682, 664, 719)),
    'catch-refused.png': ('22-refusals', (0, 628, 664, 719)),
    'release-cow.png': ('20-released', None),
    'release-no-room.png': ('29-noroom', None),
    'bucket-villager-tooltip.png': ('24-vtooltip', (464, 234, 850, 600)),
    'brewing-stand.png': ('28-brewing', (464, 234, 816, 566)),
    'bucket-strengthened-tooltip.png': ('27-brew3', (440, 220, 1000, 460)),
}

raw = sys.argv[1]
out = os.path.join(os.path.dirname(__file__), '..', '..', 'docs', '.gitbook', 'assets')
os.makedirs(out, exist_ok=True)
for name, (src, box) in CROPS.items():
    im = Image.open(os.path.join(raw, src + '.png')).convert('RGB')
    (im.crop(box) if box else im).save(os.path.join(out, name))
    print(name)
