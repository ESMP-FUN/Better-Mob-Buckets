# Install it

This step puts Better Mob Buckets on your server. It takes two minutes, and
every player can craft and catch mobs straight away.

## Step 1 - Download the file

Download `MobBuckets-<version>.jar` from the
[GitHub page](https://github.com/ESMP-FUN/Better-Mob-Buckets/releases). There
is one file, and it works on every server from Minecraft 1.21.1 up, including
26.x.

## Step 2 - Put it on the server

Drop that one file into your server's `plugins/` folder and restart the
server.

## Step 3 - Check the console

While the server starts, two lines from Mob Buckets show in the console:

```
[MobBuckets] Using the support for Minecraft 26.3.
[MobBuckets] 69 mobs can be caught.
```

The first line names your Minecraft version, the second says how many kinds
of mob have a bucket. The number is a little lower on older versions, because
mobs that don't exist there yet are left out.

On the first start it also makes the folder `plugins/MobBuckets/`, with:

* `config.yml`, the catch chances, recipes and rules, explained in the file
* `mobs.yml`, which mobs can be caught and what each bucket is crafted from
* `messages.yml`, every text players see, so you can reword or translate it
* `bucket-key.dat`, see below

## Step 4 - Keep bucket-key.dat safe

{% hint style="danger" %}
**Never delete `plugins/MobBuckets/bucket-key.dat`, and copy it along when you
move the server.** Every bucket with a mob in it is signed with it, so nobody
can make a fake bucket in creative mode and let out whatever they like.
Without the file, the mobs already in buckets can't be let out any more. On a
network where players carry items between servers, copy the same file to every
server.
{% endhint %}

## Step 5 - Join the game

Join as an operator. A short hint about the setup tour shows in chat:

<figure><img src="../.gitbook/assets/setup-reminder.png" alt="Chat: New to Mob Buckets? Take a quick tour of the main settings. Nothing is forced. [Start /mobbuckets setup]"><figcaption></figcaption></figure>

It comes back at most once a week and three times in all, and never again
once you have opened the tour.

{% hint style="success" %}
**Only testing on your own computer?** You can skip the tour: the defaults are
what most servers want. Go straight to
[Your first mob bucket](first-bucket.md).
{% endhint %}

Next: [Run the setup tour](quick-start.md).
