# Leaves or solar panels?

**A field of corn and a solar panel do the same thing: they catch sunlight, and keep a part of the energy. Which one is better at it?**

![The same sun shines on a square meter of corn and on a square meter of solar panel. What is left of the energy?](leaves.svg)

- **Level:** 2, from about 15 years old
- **Biology:** photosynthesis, glucose, and where the energy goes
- **Java:** small methods with quantities, an array, a loop and a chart
- **You get:** an empty file

Guess first: which part of the sunlight does a field of corn store in a year? 50%, 20%, 5% or 1%?

## The biology: sugar from light

A leaf makes *glucose*, a sugar, out of carbon dioxide and water. It takes energy to do that, and the energy comes from sunlight. This is *photosynthesis*. The plant uses a part of the glucose to stay alive. With the rest, it builds itself: stems, leaves, roots and seeds.

So you can measure the energy that a plant has stored: dry it, and weigh it. We calculate as if all of it were glucose, with **15.6 kJ in every gram**.

| In one year | New plants, without the water |
|---|---|
| Corn in the Netherlands | 16.4 metric tons on every hectare |
| A forest in a mild climate | 1.2 kg on every square meter |

A solar panel makes electricity. A new one on a roof turns about **22%** of the sunlight into electricity.

And this is the sunlight itself, on one square meter in De Bilt, in the middle of the Netherlands. It is the average of 30 years, in MJ:

```java
// from January to December
static final double[] SUNLIGHT = {
        73, 129, 267, 424, 542, 551,
        553, 469, 314, 188, 84, 54};
```

## Step 1: how much sun?

1. How much sunlight falls on one square meter in a whole year? Print it in MJ and in kWh.
2. How many watts is that on average, day and night, summer and winter?

Work in `src/main/java/jquanta/biology/exercises/level2/LeavesOrPanels.java`.

<details>
<summary>Hint: adding quantities in a loop</summary>

```java
Energy total = Energy.ZERO;
for (double month : SUNLIGHT) {
    total = total.add(new Energy(month, Energy.Unit.MJ));
}
```

An `Energy` divided by a `Duration` is a `Power`.

</details>

<details>
<summary>The answer</summary>

1. 3,648 MJ, or 1,013 kWh.
2. 116 watts. On a sunny afternoon it is much more, but at night there is nothing.

</details>

## Step 2: what does a plant keep?

1. How much corn grows on one square meter? A hectare is `new Area(1, Area.Unit.ha)`.
2. How much energy is in it? And in one square meter of forest?
3. Which part of the sunlight of the whole year is that, in percent?

<details>
<summary>The answer</summary>

| | New plants on 1 m² | Energy | Of the sunlight |
|---|---|---|---|
| Corn | 1.64 kg | 25.6 MJ | **0.70%** |
| Forest | 1.2 kg | 18.7 MJ | **0.51%** |

Less than one percent! And almost all life on land runs on it, also you.

</details>

## Step 3: the solar panel

1. How much electricity does one square meter of solar panel make in a year?
2. How many square meters of corn store as much energy? And of forest?
3. Draw the sunlight and the electricity of every month with `SimpleChart`. How many times as much is the best month as the worst?

<details>
<summary>The answer</summary>

1. 223 kWh.
2. 31 square meters of corn, or 43 of forest.
3. July gives 10 times as much as December.

</details>

<details>
<summary>What the chart should look like</summary>

![Two lines, for the sunlight and the solar panel. Both are low in winter and high from May to July. The line of the panel is at about a fifth of the sunlight](leaves_chart.png)

</details>

So is a solar panel simply better? Look at your chart again. What do you do in December?

<details>
<summary>What a plant can do, and a panel can't</summary>

- **A plant stores its energy.** You can eat corn in December. The electricity of a panel must be used at once, or go into a battery.
- **A plant makes itself**, out of a seed, air and water. It repairs itself, and makes new seeds. A panel comes from a factory.
- **A plant is food, wood and a home for animals.** You can't eat electricity.

"Better" depends on what you want. If you want electricity, a panel wins easily. If you are hungry, take the corn.

</details>

## Step 4: where does the energy go?

Why does a leaf keep so little? Scientists followed the light, step by step. After each step, only a part of the energy is left:

| Step | What is left |
|---|---|
| A leaf can only use some colors of the light | 53% |
| Some light goes through the leaf, or misses the green parts | 70% |
| Blue light has more energy than the leaf can use | 76% |
| Making glucose costs energy | 32% |
| The plant burns some of the glucose itself | 60% |

1. Put these numbers in an array, and multiply them in a loop. How much is left after each step? And at the end?
2. Your corn stored only 0.70%. One reason is that it isn't on the field all year. How much is it, if you only count the sunlight from May to September?

<details>
<summary>The answer</summary>

1. 53%, 37%, 28%, 9.0% and in the end **5.4%**. The step where the glucose is made costs the most.
2. From May to September, there is 2,429 MJ of sunlight. The corn stores **1.05%** of that.

So a good leaf could reach about 5%, and a real field reaches 1%. In May, the plants are still small, and most of the light falls on the soil. Sometimes it's too dry, too cold, or there is not enough food in the soil. And we only weighed what the farmer takes away, not the roots.

</details>

## Step 5: a field for you

You need about 2,000 kcal of food each day.

1. How much energy is that in a year, in MJ?
2. How many square meters of corn store that much?

<details>
<summary>The answer</summary>

1. 3,054 MJ. That is a bit less than all the sunlight on *one* square meter.
2. 119 square meters, about half a tennis court.

But you can't eat the stems and the leaves. This corn is grown to feed cows, and a cow uses most of the energy to live. So in real life, you need much more land. How much more, if you only eat the milk and the meat?

</details>

## How sure is this?

- **Measured:** the sunlight, the harvest of corn, and the panel. The harvest is the average of the Netherlands in 2016. It changes from year to year.
- **Our choice:** all plant material counts as glucose. Wood and seeds have a bit more energy in every gram, so the real percentages are a bit higher. For the forest we use a round average for all forests in mild climates.
- **Left out:** the roots of the corn. A panel on a roof also loses something: it gets hot, dirty and old, the cables take some, and it doesn't always point at the sun. And making the panel, and the fertilizer for the corn, costs energy too.
- **The steps in a leaf** are a simple calculation for a perfect day. Other scientists come to at most 4.6% for most plants, and 6% for plants such as corn.

## Extra challenges

- **Drive or eat.** A car can drive on electricity, or on alcohol made of corn. Suppose that an electric car needs 0.2 kWh for a kilometer. How far does it drive on one square meter of panel in a year? Suppose that you could turn half of the energy of the corn into alcohol, and that such a car needs 0.6 kWh for a kilometer. How far does it get?
- **Half and half.** On some fields, there are solar panels *above* the plants. Suppose that the panels cover a third of the field, and the plants grow 20% less. How much energy do they catch together?
- **The whole country.** The Netherlands has about 34,000 km² of land. How much sunlight falls on it in a year? Look up how much energy the country uses. How many percent of the land would you need with panels?

## Where the numbers come from

- **The sunlight:** [Klimaattabel De Bilt 1991-2020](https://cdn.knmi.nl/knmi/map/page/klimatologie/klimaatatlas/tabel/stationsdata/klimtab_9120_260.pdf), KNMI. It gives 364.8 kJ on every square centimeter in a year.
- **The corn:** [Groei uit grasopbrengst](https://edepot.wur.nl/526021) by Alice Booij, in the magazine Veeteelt (2020): 16.4 metric tons of dry matter on a hectare in 2016.
- **The forest:** [Synthesis of biome information](https://www.appstate.edu/~neufeldhs/ecosystems/biomessynthesis.htm), Appalachian State University.
- **The energy in glucose:** [Glucose](https://en.wikipedia.org/wiki/Glucose) on Wikipedia: 2,805 kJ for a mole, which is 180 grams.
- **The steps in a leaf:** [Photosynthetic efficiency](https://en.wikipedia.org/wiki/Photosynthetic_efficiency) on Wikipedia. The 4.6% and 6% are in [this study](https://pmc.ncbi.nlm.nih.gov/articles/PMC7358635) (2020).
- **The solar panel:** [Solar panel efficiency](https://solar.com/learn/solar-panel-efficiency/) on Solar.com: 21 to 23% for new panels.

**Next:** [How does a hummingbird survive the night?](the_hummingbird.md)
