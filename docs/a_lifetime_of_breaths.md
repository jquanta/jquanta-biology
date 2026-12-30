# How much air do you breathe in a lifetime?

**You breathe all day and all night, and you hardly ever think about it. How much air is that in your whole life? And how many trees do you need for the oxygen?**

![You breathe in air with 21% oxygen, and breathe out air with 16%. How many trees make that oxygen again?](breaths.svg)

- **Level:** 1, from about 13 years old
- **Biology:** breathing, oxygen, sport, and what trees do
- **Java:** methods with quantities, and tests that check them
- **You get:** a program with all the numbers in it, and the first lines of `main`. You write the methods, and the rest of `main`.

Do [How many blood cells do you make every second?](blood_cells.md) first, if you have never used DJUnits.

## The biology: in and out

Your body needs oxygen to get energy out of your food. That oxygen comes from the air. When you breathe in, about 21% of the air is oxygen. When you breathe out, about 16% is left. So your body takes only a small part of it.

Trees do the opposite. In the light, their leaves make sugar out of carbon dioxide and water, and oxygen is left over.

| What | In the program | How much |
|---|---|---|
| one breath, when you sit still | `QUIET_BREATH` | 0.5 liters |
| breaths in a minute, when you sit still | `QUIET_BREATHS_PER_MINUTE` | 14 |
| one breath, when you run very hard | `DEEP_BREATH` | 1.7 liters |
| breaths in a minute, when you run very hard | `FAST_BREATHS_PER_MINUTE` | 50 |
| oxygen in the air that goes in | `OXYGEN_IN` | 0.21, which is 21% |
| oxygen in the air that comes out | `OXYGEN_OUT` | 0.16, which is 16% |
| the mass of 1 cubic meter of oxygen | `OXYGEN` | 1.33 kg |

## Numbers that know what they are

| In Java | What you get |
|---|---|
| `volume.scaleBy(3)` | a `Volume` that is 3 times as big |
| `volume.divide(duration)` | a `FlowVolume`: how much flows in every second |
| `flow.multiply(duration)` | a `Volume` |
| `volume.multiply(density)` | a `Mass` |
| `volume.divide(volume)` or `mass.divide(mass)` | a `Dimensionless`: a plain number. `.si` gives you the `double` |
| `volume.format(Volume.Unit.L)` | a text with the volume in liters |

**Guess first:** how many swimming pools can you fill with the air of your whole life: **1**, **10** or **more than 100**? Think of a big Olympic pool, of 2,500 cubic meters.

## Step 1: one minute

Open `src/main/java/jquanta/biology/exercises/level1/LifetimeOfBreaths.java`, and run `main`. It says `Air when you sit still: null`, because `airFlow` is not finished.

Finish `airFlow`. It gets the volume of one breath, and how many breaths you take in a minute. How much air flows in?

Is it right? Open `LifetimeOfBreathsTest`, remove the line with `@Disabled` above the test of step 1, and run it.

<details>
<summary>Hint</summary>

How much air is it in one minute, if you take 14 breaths of half a liter? Use `scaleBy`. Then divide by the time: `ONE_MINUTE` is already in the program.

</details>

<details>
<summary>The answer</summary>

```java
return oneBreath.scaleBy(breathsPerMinute).divide(ONE_MINUTE);
```

It's 7 liters in a minute. Java prints it in cubic meters per second, and that is a very small number: about 0.000117.

</details>

## Step 2: a day, and a lifetime

1. Finish `airIn`: how much air you breathe in this time.
2. In `main`, print the air of one day in liters, and of a lifetime of 80 years in cubic meters. `ONE_DAY` and `LIFETIME` are in the program.
3. How many swimming pools is that? And how many breaths?

<details>
<summary>Hint: how many pools?</summary>

`LIFETIME` goes into `airIn`, just as `ONE_DAY`. Then divide a volume by a volume: how many times does `SWIMMING_POOL` fit in the air of your life? For the breaths, how many times does one breath fit?

</details>

<details>
<summary>The answer</summary>

```java
return flow.multiply(time);
```

- **A day:** 10,080 liters.
- **A lifetime:** about 294,000 cubic meters.
- **Swimming pools:** 118, so **more than 100**.
- **Breaths:** 589 million.

That is if you sit still for 80 years. You don't, so the real number is higher.

</details>

## Step 3: how much oxygen?

You breathe a lot of air, but you use only a small part.

Finish `oxygenFrom`: the mass of the oxygen that your body takes out of this much air. How many kilograms is that in a day? And in a lifetime? Use `Mass.Unit.kg` for the day, and `Mass.Unit.t` for metric tons.

<details>
<summary>Hint</summary>

From every 100 liters of air, 21 liters of oxygen go in, and 16 come out again. Which part does your body keep? Scale the volume of the air by that part. Then multiply it by the density of oxygen.

</details>

<details>
<summary>The answer</summary>

```java
return air.scaleBy(OXYGEN_IN - OXYGEN_OUT).multiply(OXYGEN);
```

- **A day:** 0.67 kg.
- **A lifetime:** 19.6 metric tons. That is as heavy as five Asian elephants, only in oxygen!

Is 0.67 kg right? Scientists use 0.84 kg a day for an average adult. That is more, because an adult doesn't sit still all day.

</details>

## Step 4: run!

Now you run as hard as you can. Your breaths are deeper *and* faster. How much air is that in a minute? How many times as much as when you sit still?

You don't need a new method. Use `airFlow` again, with `DEEP_BREATH` and `FAST_BREATHS_PER_MINUTE`.

<details>
<summary>The answer</summary>

85 liters in a minute, which is **12 times** as much.

Each breath is 3.4 times as big, and you take 3.6 times as many. Together that is 3.4 × 3.6, so 12 times. Your muscles need a lot of energy, so they need a lot of oxygen.

</details>

## Step 5: how many trees?

Scientists calculated how much oxygen the trees in a city make in a year. A thick tree has many more leaves than a thin one:

| Tree | How thick is the trunk? | In the program | Oxygen in a year |
|---|---|---|---|
| Thin | 3 to 8 cm | `THIN_TREE` | 2.9 kg |
| Medium | 23 to 30 cm | `MEDIUM_TREE` | 22.6 kg |
| Thick | more than 76 cm | `THICK_TREE` | 110.3 kg |

Finish `treesFor`. How many trees of each kind make the oxygen that you use in one year? Start with the air of `ONE_YEAR`.

<details>
<summary>The answer</summary>

```java
return oxygenPerYear.divide(perTree).si;
```

You use 245 kg of oxygen in a year. For that, you need:

- 84 thin trees,
- or 11 medium trees,
- or only 2.2 thick ones.

So one old tree does the work of 38 young ones. For real people, who don't sit still all year, the scientists found about 30 trees for each person, thin and thick together.

</details>

So what if somebody cuts down your trees? Do you run out of air?

<details>
<summary>No! Here is why</summary>

There is so much oxygen in the air that you can't notice it. It goes down by only about 2 molecules in every million each year, and 210,000 of every million molecules are oxygen. The scientists who counted the trees say it themselves: the oxygen of city trees is worth almost nothing to us.

And when a tree dies and rots, tiny living things use oxygen again to eat it. In the end, they use about as much as the tree made.

So trees are important for other reasons. They store carbon, they give shade, they clean the air, and many animals live in them. A good number can still be a bad reason!

</details>

## How sure is this?

- **From real sources:** the size of a quiet breath, the oxygen in the air that goes in and out, and the oxygen of the trees. The numbers for running come from a hard exercise test of 148 children and teenagers, who were 14 years old on average. Doctors tested them because they were often short of breath, so a trained runner can breathe much more.
- **Our choice:** 14 breaths in a minute (12 to 20 is normal), 80 years, and 16% oxygen in the air that comes out (it can be less, down to 13.6%).

**Left out:**

- A baby takes smaller and faster breaths.
- You move, play sports and sleep.
- The trees are from cities in the United States. A tree in a dark forest grows more slowly.

So your real number of pools is not exactly 118. It's probably higher, but "more than 100" is safe.

## Extra challenges

**Your own breath.** Sit still, and count your breaths for a minute. Change `QUIET_BREATHS_PER_MINUTE`. How many swimming pools is it now? Counting changes how you breathe, so ask somebody else to count too.

**A closed classroom.** A classroom of 150 cubic meters has 30 students in it, and all windows are closed. How many liters of oxygen do they use in one hour? Which part of the air is that? Does the oxygen run out? So why should you open a window?

<details>
<summary>The answer</summary>

They use **630 liters**, and that is only 0.4% of the air. The oxygen goes from 21% to 20.6%, so it doesn't run out.

But almost as much carbon dioxide comes in its place. Outside, only 0.04% of the air is carbon dioxide. After one hour, your classroom has about **ten times** as much. That is why you should open a window!

</details>

**Two hours of sport.** Suppose that you play sports for 2 hours a week, with 40 liters a minute. How many more swimming pools is that in your life?

<details>
<summary>The answer</summary>

**Between 6 and 7** more. You sit still for so many hours that sport doesn't change the total much. But your heart and your muscles do notice it.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **One breath:** [Tidal volume](https://en.wikipedia.org/wiki/Tidal_volume) on Wikipedia.
- **Breaths in a minute:** [What your respiratory rate says about your health](https://www.lung.org/blog/respiratory-rate-vital-signs), American Lung Association.
- **Running very hard:** [Ventilatory limitation of exercise in pediatric subjects evaluated for exertional dyspnea](https://pmc.ncbi.nlm.nih.gov/articles/PMC6361738) (2019), table 2.
- **The oxygen in the air, in and out:** [Breathing](https://en.wikipedia.org/wiki/Breathing) on Wikipedia.
- **Carbon dioxide:** [Breathing](https://en.wikipedia.org/wiki/Breathing) for the air that comes out, and [Carbon dioxide](https://en.wikipedia.org/wiki/Carbon_dioxide) for the air outside, both on Wikipedia.
- **The elephant:** [Asian elephant](https://en.wikipedia.org/wiki/Asian_elephant) on Wikipedia: about 4 metric tons for a male.
- **The trees, the 0.84 kg a day, and why it doesn't matter:** [Oxygen production by urban trees in the United States](https://auf.isa-arbor.com/content/isa/33/3/220.full.pdf) by David Nowak, Robert Hoehn and Daniel Crane (2007). They give the trunks in inches.

**Next:** [What lives in a drop of canal water?](a_drop_of_canal_water.md)
