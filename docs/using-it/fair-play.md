# Pets, claims and fair play

Buckets are a survival tool, not a way to take other players' things. This
page lists the rules that keep it fair, and the switch for each one.

<figure><img src="../.gitbook/assets/catch-refused.png" alt="Chat: This bucket is made for a Cow. A Silverfish can't be caught. This pet belongs to someone else. Only its owner can catch it. Take the lead off the Cow first."><figcaption></figcaption></figure>

When a rule stops a catch, the chat says why and nothing is used up.

## Pets belong to their owners

Only the owner can catch a tamed dog, cat, horse, parrot or other pet. Anyone
else gets "This pet belongs to someone else". The owner's name shows on the
full bucket, and stays with the pet when it is let out.

Switch: `catching.only-owner-catches-pets`, question 4 of the tour.

## Claims are respected

With **GriefPrevention** installed, inside somebody else's claim:

* catching an animal, pet or villager needs their **container trust**
  (`/containertrust <name>`);
* letting a mob out needs their **build trust** (`/trust <name>`);
* monsters can be caught anywhere, so a claim never protects a zombie.

Players with the `mobbuckets.bypass-claims` permission ignore claims.

Switch: `claims.respect-claims`, question 8 of the tour.

## Other plugins' mobs stay put

Custom bosses, shop keepers and other mobs a plugin made can't be caught, so
those plugins don't lose track of them.

Switch: `catching.protect-other-plugins-mobs`, question 5 of the tour. Leave
it on unless you know those mobs are safe to move.

## Spawner farms stay where they are built

Mobs from a monster spawner or a trial spawner can be caught like any other.
Turn it off and they can't, so nobody can carry a farm's mobs away.

Switch: `catching.spawner-mobs`, question 6 of the tour.

## Mobs that are busy

A mob on a lead, carrying a rider or riding something has to be freed first.
A villager can't be caught while someone is trading with it.

Next: [Settings the tour doesn't ask about](../getting-started/basic-configuration.md).
