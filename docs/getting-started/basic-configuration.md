# Settings the tour doesn't ask about

The tour covers the switches most servers care about. A few more things can be
changed in the files in `plugins/MobBuckets/`. None of them is needed; skip
this page if the defaults suit you.

After changing a file, run:

```
/mobbuckets reload
```

It answers with how many mobs can be caught, the same number the console
showed at start-up. Use spaces for the indents in these files, never the TAB key.

## What the buckets are crafted from

In `config.yml`, under `crafting`. Every bucket is one empty bucket, the extra
items, and some of the mob's own item. Emerald SMP wants buckets to cost a bit
more, so it asks for 4 slime balls instead of 3:

```yaml
crafting:
  normal-mobs:
    mob-item-amount: 3
    extra-items:
      slime_ball: 4
```

A crafting grid fits 9 items, so the bucket, the extra items and the mob's
items together can't be more than 9.

## Which mobs, and their items

`mobs.yml` lists every mob that can be caught, with the item for its recipe.
Remove a line to stop a mob being caught, or change its item. See
[The mob list](../reference/mob-list.md).

## The item for strengthening

In `config.yml`, `strengthening.item` is the item on top of the brewing stand,
`redstone` by default.

## Bucket pictures with a resource pack

With a resource pack that has a picture for each mob, every bucket can show
the mob peeking out of it. Set `look.pictures` to where the pictures are in the
pack, for example `"mypack:mob_bucket/"`, and a cow bucket uses the picture
`mypack:mob_bucket/cow`. This needs Minecraft 1.21.4 or newer. Players without
the pack see a normal bucket.

## The join hint

`setup.reminder: false` stops the hint about the tour that operators get when
they join.

## Every text

`messages.yml` holds every chat line, bucket name and description. Reword or
translate anything there. A changed bucket name only shows on buckets made
after the change.

Next: [Settings](../reference/settings.md), the full list.
