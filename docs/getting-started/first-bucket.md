# Your first mob bucket

This step walks through what your players will do: look up a recipe, craft a
bucket, catch a cow and let it out again. Five minutes, in survival mode.

## Step 1 - Look up the recipe

Every kind of mob has its own bucket. To see what one is made of, run the
command with the mob's name:

```
/mobbuckets recipe cow
```

<figure><img src="../.gitbook/assets/command-recipe.png" alt="Chat: Cow Bucket: Bucket, 3x Slimeball, 3x Leather. Blaze Bucket: Bucket, 3x Slime Block, 2x Iron Chain, 3x Blaze Rod"><figcaption></figcaption></figure>

A Cow Bucket is an empty bucket, 3 slime balls and 3 leather. The second line
says how to make the bucket better, which comes up in
[Better odds in a brewing stand](../using-it/strengthening.md). The picture
also shows a blaze: dangerous mobs need slime blocks and chains instead of
slime balls.

Press TAB after `recipe` to see every mob name.

## Step 2 - Craft the bucket

Put the items in a crafting table, in any order:

<figure><img src="../.gitbook/assets/crafting-cow-bucket.png" alt="A crafting table with a bucket, 3 slime balls and 3 leather spread over the grid, making a Cow Bucket with a 50% success rate"><figcaption></figcaption></figure>

Hover over the result to read it: which mob it catches, and the chance of a
catch. Whole stacks in the grid are fine, and shift-click crafts as many as you
have materials for. Empty buckets of the same kind stack up to 16.

{% hint style="info" %}
**No materials at hand?** An operator can hand out buckets instead:
`/mobbuckets give <player> cow 2`.
{% endhint %}

## Step 3 - Catch the cow

Hold the Cow Bucket, walk up close to a cow and **right-click it**:

<figure><img src="../.gitbook/assets/catch-before.png" alt="A cow standing in front of the player, who holds a Cow Bucket"><figcaption></figcaption></figure>

With the default settings it works half the time. When it works, the cow is
gone with a splash of green, and the bucket in your hand now holds it:

<figure><img src="../.gitbook/assets/catch-success.png" alt="Green slime bits where the cow was, and the chat line You caught the Cow! Right-click a block to let it out."><figcaption></figcaption></figure>

When it misses, the bucket breaks and the cow stays where it is. Craft another
and try again.

## Step 4 - Let it out

Hold the full bucket and **right-click the ground** where the cow should
stand:

<figure><img src="../.gitbook/assets/release-cow.png" alt="The cow standing on the grass facing the player, the chat line You let the Cow out, and a plain Bucket in the hand"><figcaption></figcaption></figure>

The cow comes out facing you, and you are left with a plain empty bucket,
ready for the next recipe.

That is the whole idea. The next chapter has everything players should know.

Next: [Catching mobs](../using-it/catching.md).
