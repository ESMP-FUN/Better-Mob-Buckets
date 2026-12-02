# Run the setup tour

The tour asks about the main settings one at a time, in plain words, and every
answer works straight away. Nine questions, about two minutes. The example
server in these pictures, Emerald SMP, keeps every default.

## Step 1 - Open the tour

In game, as an operator, click **[Start /mobbuckets setup]** in the chat hint,
or run:

```
/mobbuckets setup
```

The first question opens in a window:

<figure><img src="../.gitbook/assets/tour-chance.png" alt="Mob Buckets Setup (1/9): How often should a fresh bucket catch the mob? with four choices"><figcaption></figcaption></figure>

* **The top line** says where you are, here question 1 of 9.
* **The yellow line** is the question, with what it does underneath.
* **Currently** shows the setting as it is now.
* **The coloured buttons** save your answer and go to the next question.
* **Skip** goes on and leaves the setting as it is. **Back** goes to the
  question before.
* **Pause** closes the window; `/mobbuckets setup continue` carries on from
  the same question later, even after a restart. **Stop** ends the tour.

{% hint style="info" %}
**On Minecraft 1.21.5 or older** the tour shows in chat instead of a window,
with the same questions and clickable buttons.
{% endhint %}

## Step 2 - Pick the catch chances

Question 1 is how often a fresh bucket catches the mob it is made for. When a
catch fails, the bucket breaks and the mob stays where it is. Emerald SMP
clicks **1 in 2 (50%)**, the default: catching a mob is worth something, but
nobody has to craft ten buckets for one cow.

Question 2 is the same for a bucket that has been strengthened in a brewing
stand. Emerald SMP clicks **3 in 4 (75%)**.

## Step 3 - Answer the on and off questions

Questions 3 to 9 are switches. Each one has **Turn on** and **Turn off**:

<figure><img src="../.gitbook/assets/tour-strengthening.png" alt="Mob Buckets Setup (3/9): Let players strengthen buckets in a brewing stand? with Turn on and Turn off"><figcaption></figcaption></figure>

| Question | On means | Emerald SMP |
| --- | --- | --- |
| 3. Strengthen buckets in a brewing stand? | Players can raise a bucket's chance with redstone in a brewing stand | On |
| 4. Only owners can catch their own pets? | A tamed dog, cat, horse or parrot can only be caught by its owner | On |
| 5. Keep other plugins' mobs safe? | Custom bosses and shop keepers from other plugins can't be caught | On |
| 6. Can mobs from spawners be caught? | Mobs from a monster spawner or trial spawner can be caught like any other | On |
| 7. Should mobs let out of a bucket stay forever? | A mob a player let out never despawns, even a zombie | On |
| 8. Respect GriefPrevention land claims? | Catching inside someone else's claim needs their trust | On |
| 9. Show the bucket recipes in the recipe book? | Every mob bucket recipe is in the recipe book from the start | On |

Question 8 only matters with the GriefPrevention plugin. Without it, the
**Turn on** button is greyed out and says what is missing:

<figure><img src="../.gitbook/assets/tour-claims.png" alt="Question 8 of 9 with a grey Needs GriefPrevention button next to Turn off"><figcaption></figcaption></figure>

Click **Skip** there. Once GriefPrevention is installed, claims are respected
without any setup.

## Step 4 - Finish

After question 9 the tour says it is done:

<figure><img src="../.gitbook/assets/tour-finish.png" alt="Setup complete: All done! Every choice you made is already working"><figcaption></figcaption></figure>

Every answer is already saved in `config.yml` and working. There is no need to
restart or reload. Run `/mobbuckets setup` again any time to change an answer.

Next: [Your first mob bucket](first-bucket.md).
