# Is your coffee still awake when you go to bed?

**You drink a coffee or a cola at 16:00. At 23:00, you want to sleep. How much of the caffeine is still in your body?**

![A drink at 16:00, and a bed at 23:00. How much caffeine is left after 7 hours?](caffeine.svg)

- **Level:** 2, from about 15 years old
- **Biology:** how your body breaks down a substance, half-life, concentration and sleep
- **Java:** small methods, a power, a logarithm, a chart, and your own unit in DJUnits
- **You get:** an empty file

## The biology: half, and half again

Caffeine keeps you awake. In your body, it goes to almost every place with water in it, also to your brain. Your liver breaks it down.

The liver doesn't break down the same *amount* every hour, but the same *part*. If there is twice as much caffeine, it breaks down twice as much. So the time in which half of it disappears is always the same: the *half-life*. For a healthy adult, that is about **4 hours**. But people are very different: it can be anything from 2 to 8 hours.

| Drink | Caffeine |
|---|---|
| A cup of coffee, 125 mL | 60 mg |
| A can of energy drink, 250 mL | 80 mg |
| A can of cola, 330 mL | 33 mg |

**Guess first:** which part of the caffeine is left after 7 hours: about **a tenth**, **a third** or **a half**?

## Step 1: count in halves

You drink a cup of coffee at 16:00. Print how much caffeine is left after 0, 1, 2, 3, 4 and 5 half-lives. When is it?

Work in `src/main/java/jquanta/biology/exercises/level2/CaffeineAtNight.java`. Use a `Mass` for the caffeine, and a `Duration` for the time.

<details>
<summary>The answer</summary>

| Time | Caffeine left |
|---|---|
| 16:00 | 60 mg |
| 20:00 | 30 mg |
| 0:00 | 15 mg |
| 4:00 | 7.5 mg |
| 8:00 | 3.8 mg |
| 12:00 | 1.9 mg |

At breakfast, there is still some of yesterday's coffee in you.

</details>

## Step 2: at 23:00

From 16:00 to 23:00 is 7 hours. That is not a whole number of half-lives.

1. Write a method `left` that gets the mass at the start, the time and the half-life, and returns what is left.
2. How much is left at 23:00 of the coffee, the energy drink and the cola?
3. And of the coffee, if your half-life is 2 hours? Or 8 hours?

<details>
<summary>Hint: a number of half-lives that is not whole</summary>

After 3 half-lives, ½ × ½ × ½ is left, so 0.5³. In Java, that is `Math.pow(0.5, 3)`. It also works with 1.75 half-lives.

How many half-lives is it? Divide a `Duration` by a `Duration`, and take the `.si`.

</details>

<details>
<summary>The answer</summary>

| Drink | Left at 23:00 |
|---|---|
| Coffee | 17.8 mg |
| Energy drink | 23.8 mg |
| Cola | 9.8 mg |

So **30%** is left, for every drink. That is almost **a third**.

For the coffee, it is 5.3 mg with a half-life of 2 hours, and 32.7 mg with 8 hours. That is six times as much, after the same cup! So one person sleeps well after a coffee, and another one lies awake.

</details>

## Step 3: draw it

Draw the caffeine of the coffee from 16:00 until 8:00 the next morning, with `SimpleChart`. Draw three lines: for a half-life of 2, 4 and 8 hours. What do you expect: straight lines or curves?

<details>
<summary>What the chart should look like</summary>

![Three curves that start at 60 mg. They go down fast at first, and then more and more slowly. After 16 hours, about 0, 4 and 15 mg is left](caffeine_chart.png)

This is called *exponential decay*. It goes fast at first, when there is a lot, and then slower and slower. In [A billion bacteria](a_billion_bacteria.md), you saw the opposite: doubling instead of halving.

</details>

## Step 4: a small body and a large one

Two people drink the same cup of coffee. One is 40 kg, the other one 80 kg. Who has the most caffeine in every liter?

The caffeine spreads through your body, as if it is mixed with about 0.6 liters of water for every kilogram that you weigh.

1. What is the *concentration* right after the coffee, for both? And at 23:00?
2. How many milligrams of caffeine do they get for each kilogram of their body?

<details>
<summary>Hint: milligrams per liter</summary>

A `Mass` divided by a `Volume` is a `Density`. DJUnits shows that in kilograms per cubic meter. Milligrams per liter is much nicer here, so make your own unit:

```java
static final Density.Unit MG_PER_L = (Density.Unit) Density.Unit.kg_m3
        .deriveUnit("mg/L", "milligram per liter",
                1e-3, UnitSystem.SI_DERIVED);
```

You need `import org.djunits.unit.system.UnitSystem;`. Now `density.format(MG_PER_L)` works.

</details>

<details>
<summary>The answer</summary>

| | 40 kg | 80 kg |
|---|---|---|
| Body water with caffeine | 24 L | 48 L |
| At 16:00 | 2.5 mg/L | 1.25 mg/L |
| At 23:00 | 0.74 mg/L | 0.37 mg/L |
| Caffeine for each kilogram | 1.5 mg | 0.75 mg |

With half the mass, you get twice the concentration. So the same cup works twice as strongly in a small body.

</details>

The European food safety authority, EFSA, gives two limits. About 1.4 mg for each kilogram, close to bedtime, can already make some adults sleep worse. And children and teenagers should not take more than 3 mg for each kilogram in a whole day. What does that mean for the two people here? And for a second cup?

<details>
<summary>The answer</summary>

For the person of 40 kg, one coffee is 1.5 mg for each kilogram. That is just above 1.4, so close to bedtime it can disturb their sleep. A second cup makes it 3 mg for each kilogram: exactly the limit for a whole day. The person of 80 kg gets half of that.

The Dutch nutrition center gives this advice:

- **From 9 to 13 years old:** at most one cup of coffee a day.
- **From 14 to 18 years old:** at most one or two cups a day.
- **Cola and energy drinks:** better not, or only as an exception.

</details>

## Step 5: when is your last coffee?

Suppose that you want at most 10 mg left at 23:00. What is the latest time for your coffee? And for a can of cola?

<details>
<summary>Hint: turn it around</summary>

How many times must you halve 60 mg to get 10 mg? That is a question for a logarithm:

**number of halvings = log(start ÷ goal) ÷ log(2)**

In Java, that is `Math.log`. Then multiply the half-life by that number.

You can also let your program search, in steps of a minute.

</details>

<details>
<summary>The answer</summary>

- **Coffee:** it takes 10.3 hours, so drink it before **12:40**.
- **Cola:** it takes 6.9 hours, so drink it before **16:07**.

The coffee has 1.8 times as much caffeine as the cola, so you have to drink it almost 3.5 hours earlier. And twice as much caffeine always costs you exactly one half-life: 4 hours.

</details>

## How sure is this?

- **Exact:** the halving. With a half-life of 4 hours, 30% is left after 7 hours, for every drink.
- **From real sources:** the caffeine in the drinks and the half-life, both on average. A cup can have more or less: it depends on the beans, the machine and the size. A mug of 250 mL already has 120 mg.
- **Our choice:** 0.6 liters for each kilogram. In one study, the caffeine of adults spread through 37 liters. With our 0.6, that fits somebody of 62 kg. The 10 mg of step 5 is our choice too. It is not a medical limit.

**Left out:**

- The caffeine is not in your body at once. It takes up to 45 minutes before your gut has let it all in.
- How badly you sleep doesn't only depend on the milligrams.

The half-life makes the biggest difference. In one person, 9% of the coffee is left at 23:00, and in another one 55%. So your program can't tell you how *you* will sleep.

## Extra challenges

**Three coffees.** Somebody drinks a coffee at 8:00, at 12:00 and at 16:00. How much caffeine is in their body at 23:00? Draw the whole day in a chart.

<details>
<summary>The answer</summary>

**31 mg**. The most is in their body right after the last cup: 60 + 30 + 15 = 105 mg.

</details>

**Every day the same.** Drink one coffee every day at 16:00, for two weeks. Does the caffeine pile up? Try it with a half-life of 4 hours, and with one of 15 hours, which pregnant women can have.

<details>
<summary>The answer</summary>

- **4 hours:** no. After a day, almost nothing is left. The top is 61 mg every day, instead of 60.
- **15 hours:** yes. The top climbs to about **90 mg** within a week. But then it stops! With more caffeine in the body, the liver breaks down more every day, until that is just as much as one cup.

</details>

**The first 45 minutes.** Let the caffeine come in slowly, in steps of one minute, while the liver already breaks it down. How high is the top of the line now?

<details>
<summary>The answer</summary>

**56 mg** instead of 60, after 45 minutes. At 23:00, 19 mg is left instead of 17.8. So this doesn't change much.

</details>

You don't need to drink anything for this exercise. The program does it for you.

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The caffeine in the drinks, and the Dutch advice:** [Cafeïne](https://www.voedingscentrum.nl/encyclopedie/cafeine.aspx), Voedingscentrum, the nutrition center of the Netherlands. It gives 20 mg for a glass of cola of 200 mL, so a can of 330 mL has 33 mg.
- **The half-life:** [EFSA explains caffeine](https://www.efsa.europa.eu/sites/default/files/corporate_publications/files/efsaexplainscaffeine150527.pdf), European Food Safety Authority (2015).
- **The two limits:** [Caffeine](https://www.efsa.europa.eu/en/topics/topic/caffeine), European Food Safety Authority.
- **The 37 liters:** [Effects of moderate exercise on the pharmacokinetics of caffeine](https://pubmed.ncbi.nlm.nih.gov/2060565/) (1991), with 12 volunteers. It also found a half-life of 4 hours at rest.
- **The liver, the 45 minutes and the 15 hours:** [Caffeine](https://en.wikipedia.org/wiki/Caffeine) on Wikipedia.

**Next:** [Leaves or solar panels?](leaves_or_solar_panels.md)
