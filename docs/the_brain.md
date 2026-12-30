# Does your brain run on 20 watts?

**Your brain is only 2% of your mass. But even while you sit still and do nothing, it uses about a fifth of all your energy. How many watts is that, and how many sugar cubes a day?**

![Sugar goes into your brain, and your brain uses watts, just like a lamp](brain.svg)

- **Level:** 1, from about 13 years old
- **Biology:** your brain, energy and sugar (glucose), and growing up
- **Java:** methods with quantities, two methods with the same name, arrays and a loop
- **You get:** a program with all the numbers in it, and the first lines of `main`. You write the methods, and the rest of `main`.

Do [How many blood cells do you make every second?](blood_cells.md) first, if you have never used DJUnits.

## The biology: an expensive organ

Your brain never stops. Even when you sleep, its cells send signals to each other all the time, and that costs energy. Your brain gets almost all of that energy from one kind of sugar: *glucose*. Your blood brings it in. The brain can store only a little glucose itself, so it needs a fresh supply all day. When you sit still and haven't eaten, your brain takes about 60% of the glucose in your blood.

Scientists measured how much glucose the brain takes up, from babies to adults. In your program, you find their numbers for an adult man:

| What | In the program | How much |
|---|---|---|
| his body | `BODY` | 68.6 kg |
| his brain | `BRAIN` | 1450 g |
| the energy his body uses at rest, in one day | `RESTING_ENERGY` | 1727.6 kcal |
| the glucose his brain takes up in one day | `BRAIN_GLUCOSE` | 88.8 g |
| the energy in 1 gram of glucose | `ENERGY_PER_GRAM` | 3.72 kcal |

*kcal* means kilocalorie. It's the unit on most food labels. *At rest* means: lying still, awake, not eating, not cold. Your body still uses energy then, for your heart, your lungs, your brain and keeping you warm.

## Numbers that know what they are

| In Java | What you get |
|---|---|
| `energy.divide(duration)` | a `Power`: energy per second, in watts |
| `power.multiply(duration)` | an `Energy` |
| `energy.divide(power)` | a `Duration`: how long the energy lasts |
| `power.divide(power)` or `mass.divide(mass)` | a `Dimensionless`: a plain number. `.si()` gives you the `double` |
| `mass.getInUnit(Mass.Unit.g)` | a `double`: how many grams |
| `power.scaleBy(0.2)` | a `Power` that is 0.2 times as big |

A watt is one joule per second. A lamp of 60 watts uses 60 joules every second.

**Guess first:** when does your brain take the largest part of all the energy that your body uses at rest: when you are **a baby**, **4 years old**, or **an adult**?

## Step 1: your body at rest

Open `src/main/java/jquanta/biology/exercises/level1/BrainPower.java`, and run `main`. It says `Your body at rest: null`, because `powerOf` is not finished.

Finish `powerOf`: the power of something that uses this much energy in one day. Then add a line to `main` that prints 20% of the power of the body.

<details>
<summary>Hint</summary>

Suppose you read 300 pages in 3 days. How many pages per day is that? What did you do with the two numbers?

`ONE_DAY` is already in the program.

</details>

<details>
<summary>The answer</summary>

```java
return perDay.divide(ONE_DAY);
```

```java
System.out.println("20% of it: " + body.scaleBy(0.2));
```

`83.66062963 W`: about 84 watts. Lying still, your body uses as much as an old 60-watt light bulb, and a bit more. The food you eat in a day is spread over 86,400 seconds, so 1727.6 kcal gives only 84 joules per second.

20% of it is 16.7 watts.

</details>

## Step 2: the sugar of your brain

Did the brain really use 20%? Calculate it from the glucose.

1. Finish `energyIn`: the energy in this much glucose.
2. In `main`, calculate the power of the brain: `powerOf(energyIn(BRAIN_GLUCOSE))`.
3. Finish the two `percent` methods: how many percent the part is of the whole. Print how many percent the brain is of the power of the body, and of the mass of the body.

The two `percent` methods have the same name. That is allowed in Java, because one wants two `Power`s and the other two `Mass`es. Java looks at what you give it, and picks the right one.

<details>
<summary>Hint</summary>

`ENERGY_PER_GRAM` is the energy in 1 gram. You need it as many times as there are grams: `glucose.getInUnit(Mass.Unit.g)` gives you that number.

For the percent: if you scored 15 out of 20, that is 15 divided by 20, times 100.

</details>

<details>
<summary>The answer</summary>

```java
return ENERGY_PER_GRAM.scaleBy(glucose.getInUnit(Mass.Unit.g));
```

```java
return 100 * part.divide(whole).si();
```

| | Brain | Of the body |
|---|---|---|
| Power | **16.0 watts** | 19.1% |
| Mass | 1.45 kg | 2.1% |

So "2% of the mass, 20% of the energy" is right. But the "20 watts" is a bit too much for this man: it's 16 watts. That is less than an old light bulb.

</details>

## Step 3: one kilogram

2% of the mass, and almost 20% of the power. So a kilogram of brain must use much more than a kilogram of the rest of you. How much more?

Finish `perKilogram`. Use it for the brain, and for the rest of the body. You can take the brain off with `subtract`: `body.subtract(brain)` and `BODY.subtract(BRAIN)`.

<details>
<summary>Hint</summary>

If 2 kilograms use 10 watts, how much does 1 kilogram use? You need the mass as a plain number of kilograms: `mass.getInUnit(Mass.Unit.kg)`.

</details>

<details>
<summary>The answer</summary>

```java
return power.scaleBy(1 / mass.getInUnit(Mass.Unit.kg));
```

| | Per kilogram |
|---|---|
| Brain | 11.0 watts |
| The rest of the body | 1.0 watt |

A kilogram of brain uses about **11 times** as much as a kilogram of the rest of you. Scientists say "10 times as much as you would expect from its weight".

</details>

## Step 4: one sugar cube

A sugar cube is about 4 grams. Suppose it were pure glucose.

1. Finish `howLong`: how long this energy lasts at this power. How many minutes does one sugar cube keep your brain going? Use `.format(Duration.Unit.min)`.
2. How many sugar cubes is `BRAIN_GLUCOSE`, for one day?
3. A good LED lamp uses 8.5 watts (`LED_LAMP`), and gives as much light as an old bulb of 60 watts. How many LED lamps could your brain keep on?

<details>
<summary>Hint</summary>

For 2 and 3, divide two quantities of the same kind. You get a `Dimensionless`, and `.si()` gives the plain number.

</details>

<details>
<summary>The answer</summary>

```java
return energy.divide(power);
```

```java
Duration one = howLong(energyIn(SUGAR_CUBE), brain);
System.out.println("One sugar cube lasts "
        + one.format(Duration.Unit.min));
System.out.printf("Sugar cubes in a day: %.1f%n",
        BRAIN_GLUCOSE.divide(SUGAR_CUBE).si());
System.out.printf("LED lamps: %.1f%n", brain.divide(LED_LAMP).si());
```

1. 65 minutes: a bit more than an hour.
2. 22 sugar cubes a day, only for the brain.
3. 1.9: almost two LED lamps.

Don't eat 22 sugar cubes now! Your body makes glucose out of almost all food, such as bread, rice and potatoes.

</details>

## Step 5: from baby to you

The program also has the numbers for boys and girls from 0 to 15 years old. `BOYS_GLUCOSE[4]` is the glucose of the brain of a boy of 4, and `BOYS_RESTING[4]` the energy his body uses at rest, in one day.

1. Finish `brainShare`: how many percent of the resting energy the brain uses. You have all the methods for it already.
2. In `main`, make a loop over all ages, and print the share for boys and for girls.
3. Draw both as lines with `SimpleChart`.

<details>
<summary>Hint: a loop and a chart</summary>

```java
SimpleChart chart = new SimpleChart(
        "How much of your resting energy goes to your brain?");
chart.setXAxis("Age (years)");
chart.setYAxis("Brain (% of the resting energy)");
for (int age = 0; age < BOYS_GLUCOSE.length; age++) {
    chart.addPoint("Boys", age,
            brainShare(BOYS_GLUCOSE[age], BOYS_RESTING[age]));
}
chart.show();
```

Add the girls in the same loop.

</details>

<details>
<summary>The answer</summary>

```java
return percent(powerOf(energyIn(glucosePerDay)),
        powerOf(restingPerDay));
```

| Age | Boys | Girls |
|---|---|---|
| 0 | 53% | 60% |
| 1 | 41% | 43% |
| 4 | **66%** | **65%** |
| 13 | 33% | 35% |

An adult man uses 19% (step 2). A child of **4 years old** uses **two thirds** of their resting energy for their brain! Their brain is not much bigger than yours, but it is busy building: it makes many more connections between its cells than it will need later. While you grow up, it removes the ones you don't use.

At 1 year old, the line goes down. In that year, a baby's body grows very fast, so the rest of the body needs more of the energy.

The scientists saw something else as well. Children grow slowest at just the age when their brain needs the most energy. It looks as if the body has to wait for the brain.

</details>

<details>
<summary>What the chart should look like</summary>

![Two lines, for boys and girls. They start at about 55%, go down at 1 year, are highest at 4 years with about 65%, and then go down to about 30% at 15 years](brain_chart.png)

</details>

So does your brain run on 20 watts? Print the power of the brain of a boy, with `powerOf(energyIn(BOYS_GLUCOSE[age]))`, for every age.

<details>
<summary>The answer</summary>

At 5 years old, it's **30 watts**: almost twice as much as an adult. At 13, it's still 24 watts for a boy, and 22 watts for a girl. So your brain probably runs on *more* than 20 watts!

</details>

## How sure is this?

- **From real sources:** the glucose and the energy at rest. Scientists measured the glucose with brain scans, in children and adults of different ages. They drew a smooth line through those measurements, and the numbers in your program come from that line. The energy at rest was not measured in the same children: it comes from formulas that use age and mass.
- **Our choice:** a sugar cube of 4 grams (they are 3 to 5 grams), and an LED lamp of 8.5 watts.

**Left out:**

- The brain doesn't burn all of its glucose. It also builds with some of it. So the real watts are a bit lower than your program says.
- A sugar cube is not pure glucose, but another sugar. Your body splits it into glucose and *fructose*.

So is it exactly 15.99682667 watts? No. "About 16 watts for an adult, more for a child" is an honest answer. And no two people are the same.

## Extra challenges

**A woman.** An adult woman in the same study has a body of 51.1 kg, a brain of 1310 g, a resting energy of 1243.4 kcal a day, and her brain takes up 80.2 g of glucose a day. Calculate the watts and the two percentages. Why is her percentage higher?

<details>
<summary>The answer</summary>

Her brain uses **14.4 watts**. That is 24.0% of her power at rest, and her brain is 2.6% of her mass. Her brain is a bit smaller than his, but the rest of her body is *much* smaller. So her brain is a larger part of the whole.

</details>

**A hard test.** When you think hard, the blood flow in a part of your brain changes by 5% or less. Suppose that your whole brain used 5% more during a test of one hour. How many kcal is that extra, and how many grams of glucose? Use `power.multiply(duration)`. Does thinking hard make you hungry?

<details>
<summary>The answer</summary>

0.69 kcal extra, or **0.19 grams** of glucose. That is about a twentieth of a sugar cube. So if you are hungry after a test, it isn't because of the energy that your brain used.

</details>

**Your breakfast.** Look at the label of something you eat for breakfast, and find the kcal of one serving. How many hours could that keep your brain going?

<details>
<summary>The answer</summary>

Your brain needs almost 14 kcal in an hour. So a breakfast of 200 kcal would last for **14.5 hours**. But the rest of your body wants to eat as well!

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The glucose and the resting energy:** tables S1 and S2 of [Metabolic costs and evolutionary implications of human brain development](https://doi.org/10.1073/pnas.1323099111) by Christopher Kuzawa and others (2014), also for the 3.72 kcal per gram, the extra connections, and how slowly children grow. It also says that the brain of an adult man uses 19.1%, the same as your program.
- **The brain:** [Human brain](https://en.wikipedia.org/wiki/Human_brain) on Wikipedia: 2% of your mass, up to 20% of your energy, the 60% of your blood glucose and the small store.
- **10 times, and 5% or less:** [Appraising the brain's energy budget](https://doi.org/10.1073/pnas.172399499) by Marcus Raichle and Debra Gusnard (2002).
- **The sugar cube:** [Sugar cube](https://en.wikipedia.org/wiki/Sugar_cube) on Wikipedia.
- **The lamp:** [LED lamp](https://en.wikipedia.org/wiki/LED_lamp) on Wikipedia.

**Next:** [How much air do you breathe in a lifetime?](a_lifetime_of_breaths.md)
