# From shrew to blue whale

**The heart of a shrew beats more than 11 times in a second, and the shrew lives for about 3 years at most. An elephant's heart beats once in 2 seconds, and it can live for almost 80 years. Does every animal get the same number of heartbeats?**

![A shrew of 8 grams, a human of 70 kilograms and a blue whale of 70 tons. Is there one rule for all of them?](whale.svg)

- **Level:** 3, from about 17 years old
- **Biology:** metabolism, body size, heart rate and lifespan
- **Java:** records, a list, functions as parameters, and fitting a line through data
- **You get:** an empty file. You design the program yourself

You need powers and logarithms. It helps if you did [Your brain](the_brain.md) first, for the power of a body at rest.

## Your animals

*At rest* means lying still, awake, not eating, and not cold. The longest life is the oldest animal of its kind that we know of. Most animals die much younger.

| Animal | Mass | Power at rest | Heartbeats per minute | Longest life |
|---|---|---|---|---|
| Common shrew | 8.4 g | 0.348 W | 684 | 3.2 years |
| House mouse | 18 g | 0.271 W | 600 | 4 years |
| Rat | 206.9 g | 1.404 W | 325 | 3.8 years |
| Rabbit | 2,167.9 g | 7.395 W | 265 | 13 years |
| Human | 70 kg | 82.78 W | 70 | 122.5 years |
| Cow | 347 kg | 306.77 W | 66 | 20 years |
| Asian elephant | 3,672 kg | 2,336.5 W | 30 | 79.6 years |

There is no blue whale in this table. Nobody can keep one still in a laboratory to measure its power. You will predict it.

**Guess first:** how many times does your heart beat in your whole life: about **a million**, **a hundred million** or **a few billion** times?

## Step 1: one kilogram of animal

Put the animals in your program. Calculate the power for each kilogram of animal. Who burns the most?

Work in `src/main/java/jquanta/biology/exercises/level3/ShrewToWhale.java`.

<details>
<summary>Hint: a good design</summary>

A `record` fits: an animal has a name, a `Mass`, a `Power`, a heart rate and a `Duration`. Put all animals in a `List`. Then you can add an animal later, without changing the rest of your program.

</details>

<details>
<summary>The answer</summary>

| Animal | Watts for each kilogram |
|---|---|
| Shrew | 41.4 |
| Mouse | 15.1 |
| Rat | 6.8 |
| Rabbit | 3.4 |
| Human | 1.2 |
| Cow | 0.9 |
| Elephant | 0.6 |

A gram of shrew burns **65 times** as much as a gram of elephant. That is why a shrew eats two to three times its own weight every day.

</details>

## Step 2: from mouse to elephant

An elephant is about 204,000 times as heavy as a mouse. Does it also need 204,000 times as much power?

Suppose that the power grows with the mass like this:

**power = power of the mouse × (mass ÷ mass of the mouse)ᵇ**

There are three ideas about the exponent *b*:

- **b = 1:** every gram of animal needs the same.
- **b = 2/3:** an animal loses heat through its skin. If it's twice as long, it has 4 times as much skin, and 8 times as much mass.
- **b = 3/4:** in 1932, the Swiss scientist Max Kleiber found this in his measurements. It is called *Kleiber's law*.

Predict the power of the elephant from the mouse, with each exponent. Which one is the closest to the real 2,336.5 watts?

<details>
<summary>The answer</summary>

| b | Elephant |
|---|---|
| 1 | 55,300 W |
| 2/3 | 939 W |
| 3/4 | 2,601 W |

With b = 1, the elephant would make as much heat as 25 electric kettles, and it could never lose it. It would cook itself.

3/4 is the closest. But that is only one mouse and one elephant. Can you trust that?

</details>

## Step 3: a line through all animals

Use all animals. If you draw them in a normal chart, the elephant is far away on the right, and all the small ones are on top of each other in a corner. So draw the *logarithm* of the mass and of the power. Then every step on the axis is 10 times as much.

And something nice happens. A power law becomes a straight line, and its slope is the exponent:

**log(power) = b × log(mass) + a**

1. Draw all animals in one `SimpleChart`, with `Math.log10` of the kilograms and of the watts.
2. Find the best line through the points. What is its slope?
3. Predict the power of a blue whale of 70 metric tons.

<details>
<summary>Hint: how do you read the axis?</summary>

`SimpleChart` has no logarithmic axis, so you see the powers of ten yourself. 0 is 1 kg, 1 is 10 kg, 2 is 100 kg, and -2 is 10 grams.

Give every animal its own name in `addPoint`. A name with only one point becomes a dot.

</details>

<details>
<summary>Hint: the best line</summary>

The best line makes the squares of all distances to the points as small as possible. For that, you need the average of all x and the average of all y:

**slope = sum of (x − average x)(y − average y) ÷ sum of (x − average x)²**

The line goes through the point of the two averages. So:

**a = average y − slope × average x**

You need it again in step 4, for the heart rate and the lifespan. So let your method take a function that says which value you want:

```java
static Line fit(List<Animal> animals, ToDoubleFunction<Animal> value)
```

Then you call it with `fit(animals, animal -> ...)`. `ToDoubleFunction` is in `java.util.function`.

</details>

<details>
<summary>What the chart should look like</summary>

![Seven dots almost on a straight line that goes up. From left to right: shrew, mouse, rat, rabbit, human, cow and elephant](whale_power_chart.png)

From left to right: shrew, mouse, rat, rabbit, human, cow and elephant. From 8 grams to almost 4 tons, and they are almost on one line!

</details>

<details>
<summary>The answer</summary>

The slope is **0.70**. That is right between 2/3 and 3/4.

The blue whale needs 12.7 kW, about as much as 6 kettles.

</details>

So who is right, 2/3 or 3/4? Remove the shrew from your list, and look at the slope again. Then put it back, and remove the elephant.

<details>
<summary>What scientists think</summary>

Without the shrew, the slope is 0.73, close to 3/4. Without the elephant, it's 0.67, close to 2/3! One animal changes your answer, so seven animals are not enough to decide. The shrew is a strange one: it burns 2 to 3 times as much as other animals of its size.

Scientists have argued about this for almost a hundred years, with hundreds of species. In 2003, two of them found 2/3 after they left out some groups, such as shrews and cows. In 2004, others found 3/4. It seems to depend on which animals you choose, and small ones may follow another slope than large ones.

What everybody agrees on: it's not 1. Large animals burn less in every gram.

You can see what it means for your prediction. If you start from the elephant, the whale needs 16.7 kW with 2/3, and 21.3 kW with 3/4. A prediction outside your data is never sure.

</details>

## Step 4: a slow heart and a long life

Use your method for two other lines: the heartbeats per minute, and the longest life.

1. What are the two slopes?
2. What do you notice about them? What does that say about the number of heartbeats in a life?
3. Which heart rate do you predict for the blue whale?

<details>
<summary>The answer</summary>

1. **−0.24** for the heart rate, and **+0.26** for the longest life.
2. They are almost exactly opposite. If an animal is 10,000 times as heavy, its heart beats about 10 times as slowly, and it lives about 10 times as long. Multiply the two, and the mass disappears! So the number of heartbeats should be about the same for all of them.
3. 16 times a minute.

In 2019, scientists stuck a sensor on a blue whale, with suction cups. Deep under water, its heart beat 4 to 8 times a minute, and sometimes only 2. Back at the surface, it was 25 to 37 times. So 16 is somewhere in between.

</details>

## Step 5: the heartbeats of a life

Now check it. Calculate the number of heartbeats in the longest life of every animal. For the blue whale, use 15 beats per minute and 110 years. Draw them in a chart, with the logarithm of the mass on the x-axis. Who doesn't fit?

<details>
<summary>What the chart should look like</summary>

![Eight dots. Seven of them are between 0.6 and 1.8 billion heartbeats. The human is far above them, at 4.5 billion](whale_heartbeats_chart.png)

From left to right: shrew, mouse, rat, rabbit, human, cow, elephant and blue whale.

</details>

<details>
<summary>The answer</summary>

| Animal | Heartbeats, in billions |
|---|---|
| Shrew | 1.15 |
| Mouse | 1.26 |
| Rat | 0.65 |
| Rabbit | 1.81 |
| **Human** | **4.51** |
| Cow | 0.69 |
| Elephant | 1.26 |
| Blue whale | 0.87 |

From a shrew to a whale, it's **about a billion**. The whale is more than 8 million times as heavy as the shrew. But without the human, the highest number of heartbeats is less than 3 times the lowest.

Only the human doesn't fit. We live much longer than an animal of our size should.

And you? The 4.51 billion is for the oldest human ever. If you live for 80 years, with 70 beats per minute, your heart beats 2.9 billion times. So **a few billion** is right.

</details>

So do you die when your heartbeats are used up? Then sport would be bad for you!

<details>
<summary>No. Here is why</summary>

Two things that go together are not always cause and effect. Your heart has no counter. A large animal has a slow heart *and* a long life, but that doesn't mean that the one makes the other.

And if you play sports, your heart beats faster for an hour, but slower in all the other hours. Sport is good for you.

The scientist who wrote about this in 1997 also thought that the heart rate only shows how fast an animal burns energy. He said that nobody knows yet if a slower heart makes people live longer.

</details>

## How sure is this?

- **Exact:** the best line through your seven points.
- **From real sources:** the mass, the power and the longest life. They come from a database of animals. A single very old animal decides the longest life, and we know many more very old people than very old shrews. That makes the human look even more special. The 15 beats of the blue whale were never measured as an average. That number comes from a line through other animals, just like yours. So it can't prove that your line is right!
- **Our choice:** for most animals, we took the middle of the normal heart rates. For a mouse, that is 450 to 750. 70 for a human is a normal value. And a whale of 70 tons is an average one. The largest are more than twice as heavy.

**Left out:**

- Bats and birds. They live much longer than a mouse of the same size.

So "about a billion" can be half a billion or two billion for one animal. That sounds like a lot, but the masses go from 8 grams to 70 tons.

## Extra challenges

**Sugar for a day.** How many grams of glucose does each animal burn at rest in one day, with 15.6 kJ in a gram? How many percent of its own mass is that?

<details>
<summary>The answer</summary>

| Animal | Glucose a day | Of its own mass |
|---|---|---|
| Shrew | 1.9 g | **23%** |
| Mouse | 1.5 g | 8.3% |
| Rat | 7.8 g | 3.8% |
| Rabbit | 41 g | 1.9% |
| Human | 458 g | 0.65% |
| Cow | 1.7 kg | 0.49% |
| Elephant | 12.9 kg | **0.35%** |

The tiny shrew burns more than the mouse, although the mouse is twice as heavy.

</details>

**A giant mouse.** Suppose that a mouse grows to the size of an elephant, but every gram keeps burning as before. How much power does it make for each square meter of skin? Take a ball with the density of water. Compare it with a real elephant.

<details>
<summary>The answer</summary>

**4,800 watts** for each square meter. A real elephant makes 203, and a real mouse 82. So the giant mouse has to lose 24 times as much heat through its skin as an elephant. It would get far too hot.

</details>

**How sure is your slope?** Leave out one animal at a time, and calculate the slope each time. What is the lowest, and what is the highest?

<details>
<summary>The answer</summary>

The lowest is **0.67**, without the elephant. The highest is **0.73**, without the shrew. For the other animals, it stays between 0.69 and 0.70. So the animals at the two ends of your line decide the most.

</details>

**Your own animal.** Choose another mammal, and predict its power, its heart rate and its longest life. Then look them up in the database AnAge. How far off are you?

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The mass, the power and the longest life:** [AnAge](https://genomics.senescence.info/species/entry.php?species=Sorex_araneus), the database of animal aging, for example the page of the common shrew.
- **The heart of the shrew, and why it is special:** [Basic functional properties of the cardiac muscle of the common shrew](https://cob.silverchair.com/jeb/article-pdf/145/1/339/2453777/jexbio_145_1_339.pdf) by Matti Vornanen (1989). What it eats: [Common shrew](https://en.wikipedia.org/wiki/Common_shrew) on Wikipedia.
- **The hearts of the mouse, rat, rabbit, cow and elephant:** [Resting heart rates](https://www.msdvetmanual.com/multimedia/table/resting-heart-rates), MSD Veterinary Manual.
- **The heart of the blue whale:** [Extreme bradycardia and tachycardia in the world's largest animal](https://pmc.ncbi.nlm.nih.gov/articles/PMC6911174) by Jeremy Goldbogen and others (2019).
- **Kleiber's law, and 3/4:** [Kleiber's law](https://en.wikipedia.org/wiki/Kleiber%27s_law) on Wikipedia.
- **2/3:** [Mammalian basal metabolic rate is proportional to body mass^(2/3)](https://pmc.ncbi.nlm.nih.gov/articles/PMC153045) by Craig White and Roger Seymour (2003).
- **About a billion heartbeats:** [Rest heart rate and life expectancy](https://pubmed.ncbi.nlm.nih.gov/9316546/) by Herbert Levine (1997).

This was the last exercise about biology. There is more about bacteria, viruses and medicine in JQuanta Health.

**Next:** [How do bacteria beat an antibiotic?](https://jquanta.dev/health/exercises/docs/level-3/2_bacteria_that_beat_a_drug/bacteria_that_beat_a_drug.html), in JQuanta Health.
