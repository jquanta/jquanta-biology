# How fast can evolution go?

**In 1848, almost all peppered moths in Manchester were light. Fifty years later, almost all were dark. Can hungry birds do that?**

![On a light tree, you see the dark moth. On a dark tree, you see the light one](moth.svg)

- **Level:** 3, from about 17 years old
- **Biology:** natural selection, and how genes hide
- **Java:** records, enums, lists of objects, and searching with a simulation
- **You get:** an empty file. You design the program yourself

It helps if you have made a simulation with chance before, such as [How does measles go through a school?](https://jquanta.dev/health/exercises/docs/level-2/1_measles_at_school/measles_at_school.html) in JQuanta Health.

## The biology: moths and soot

The peppered moth is active at night, and rests on trees during the day. Most of them were light, with dark spots. On a tree with light *lichens*, you hardly see them.

Then came the factories. Their smoke killed the lichens, and soot made the trees black. In Manchester, somebody caught a dark moth in 1848. By 1895, 98% of them were dark. A hundred years later, the air was much cleaner, and the dark moths almost disappeared again.

The idea: birds eat the moths that they see. The others have children, who look like them. That is *natural selection*.

**Guess first:** the trees are black, so birds find light moths more easily. How many times as often must a dark moth survive as a light one, to take over a whole city in 50 years: about **1.4 times**, **5 times** or **50 times**?

## Step 1: do birds really choose?

Michael Majerus wanted to know for sure. From 2002 to 2007, he released 4864 moths in clean air near Cambridge, and looked the next morning how many were gone.

| | Released | Eaten |
|---|---|---|
| Light | 4522 | 963 |
| Dark | 342 | 100 |

Which part of the light ones survived a day? And of the dark ones? How many times as often did a dark moth survive as a light one?

<details>
<summary>The answer</summary>

79% of the light ones, and 71% of the dark ones. So a dark moth survived **0.90** times as often.

Scientists looked at every year separately, and found 0.91. Remember this number. You will need it in step 4.

</details>

## Step 2: a moth with genes

The color comes from one gene. Every moth has two copies: one from its mother, and one from its father. One dark copy is enough to make the moth dark. A child gets one of the two copies of each parent, by chance.

Make a population of 20,000 moths, of which 1% is dark. Then make the next generation, just as large: every child has a random mother and a random father. There is one generation per year.

What happens in 50 years if no bird eats anything?

Work in `src/main/java/jquanta/biology/exercises/level3/PepperedMoth.java`.

<details>
<summary>Hint: a good design</summary>

A gene and a color are not the same! A dark moth can have a light gene. With two enums, you can't mix them up:

```java
enum Color { DARK, LIGHT }

enum Gene { DARK, LIGHT }

record Moth(Gene fromMother, Gene fromFather) {

    Color color() {
        // When is a moth dark?
    }

    Gene pass(Random random) {
        // Which gene does a child get?
    }
}
```

</details>

<details>
<summary>Hint: how do you begin with 1% dark moths?</summary>

99% are light, and a light moth needs *two* light genes. If a share `q` of all genes is light, then `q × q` of the moths are light. So `q` is the square root of 0.99.

</details>

<details>
<summary>The answer</summary>

Almost nothing. In three runs, we had 0.7%, 1.2% and 1.3% dark moths after 50 years. A color doesn't win just because one copy is enough.

</details>

## Step 3: Manchester

Now let the birds choose. Dark moths always survive, and light ones a bit less often. Only who survives can be a parent.

In 1924, J.B.S. Haldane wondered how strong this must have been. He began with 1% dark moths in 1848, and 99% fifty generations later. Let your program search: how often must a light moth survive, compared to a dark one?

<details>
<summary>Hint: searching</summary>

Start with 1, which means no difference. Simulate 50 years. Not enough dark moths? Then lower it by 0.01, and try again.

</details>

<details>
<summary>The answer</summary>

About 0.7 times as often. So dark moths survived more than **1.4 times** as often as light ones.

Haldane had no computer. He found 1.5 times, with only a formula.

</details>

<details>
<summary>What the chart should look like</summary>

![The share of dark moths goes up fast between year 7 and year 27, from 10% to 95%, and then slowly to 99%](moth_chart.png)

</details>

Now change one thing. Suppose that 95% was dark in the end, instead of 99%. Search again.

<details>
<summary>The answer</summary>

Now you only need 1.23 times, so about half of the advantage!

Look at your chart again. The last few percent take very long. So the answer depends on a few light moths that somebody did or didn't see, more than a hundred years ago. In 2020, two scientists wrote that 1.15 to 1.3 times is more likely than 1.5.

</details>

## Step 4: from one day to one year

Back to Cambridge. While Majerus did his experiment, the dark moths there became rarer: from 12% in 2001 to 1% in 2007.

1. How many times as often did a dark moth survive as a light one, *per generation*?
2. In step 1, you found 0.90 *per day*. How many days must the moths live, if the birds are the reason?

<details>
<summary>The answer</summary>

1. About 0.65 times as often.
2. **About 4 days**, because 0.90 × 0.90 × 0.90 × 0.90 = 0.66.

And how long do these moths live in the wild? Several days! So the birds are enough to explain it. You have just checked a famous idea with two independent measurements.

</details>

## Step 5: hiding

Begin with 99% dark moths, and make the air clean at once. Use your number from step 4.

1. Which part of the *genes* is light at the start?
2. How long does it take until less than 5% of the moths are dark?

<details>
<summary>The answer</summary>

1. 10%, although only 1% of the moths are light. The other light genes are hidden inside dark moths, where no bird can see them.
2. About 32 years.

This is why a species can change back. What seemed to be gone was only hidden.

</details>

What if nobody ever had a light gene anymore?

<details>
<summary>The answer</summary>

Then your program never gets a light moth again, however clean the air is. Selection can only choose from what is there. In real life, a new mutation could bring it back, but that can take very long.

</details>

## How sure is this?

- **By chance:** who the parents are, and which gene they pass on. So your numbers are a bit different in every run.
- **From real sources:** the moths that were eaten, and the 12% and 1% near Cambridge. In the last year, that 1% was only a few moths, so your 0.65 could also be a bit higher or lower. The 1% and the 99% in Manchester are estimates from old reports. That is why the answers of scientists are so different.
- **Our choice:** 20,000 moths, and birds that choose equally in every year.

**Left out:**

- Moths fly from one place to another. In the northwest of England, scientists who included that found a weaker difference: about 0.8 per generation.

So nobody knows if it was 1.2 or 1.5 times. But it was not 5 times: a small advantage is enough, if it lasts for 50 years. Evolution didn't have a plan here, and no moth changed its color. Only the numbers changed.

## Extra challenges

**A small island.** Do step 2 again with only 20 moths, of which 10% is dark. Run it ten times. What happens now, even without birds?

<details>
<summary>The answer</summary>

In most runs, the dark moths are **gone** after 50 years. We ran it 1,000 times, and that happened in 91% of them. In 2%, all moths were dark.

On a small island, chance alone can remove a color. This is called *genetic drift*. With 20,000 moths, you saw almost nothing of it.

</details>

**The other way around.** Suppose that a moth needs *two* dark genes to be dark. How long does it take now, from 1% to 99%? Use the 0.7 of step 3.

<details>
<summary>The answer</summary>

About **45 years** instead of 50. But the chart looks very different. Now it is slow at the *start*, because the few dark genes are hidden inside light moths. At the end it is fast, because no light gene can hide anymore.

</details>

**Two cities.** One has black trees, and one has clean trees. Let 5% of the moths move to the other city every year. Light moths survive 0.7 times as often in the black city, and dark ones 0.65 times in the clean city. Can both colors stay?

<details>
<summary>The answer</summary>

**Yes.** After 200 years, about 89% is dark in the black city, and about 12% in the clean one. Without moving, it is almost 100% and 0%. Every year, new moths bring back the color that the birds take away.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The experiment, and the dark moths near Cambridge:** [Selective bird predation on the peppered moth: the last experiment of Michael Majerus](https://pmc.ncbi.nlm.nih.gov/articles/PMC3391436/) (2012).
- **Haldane, and why 1.5 is probably too much:** [Fifty per cent and all that: what Haldane actually said](https://eprints.whiterose.ac.uk/id/eprint/160446/) (2020).
- **The northwest of England:** [Selection and gene flow on a diminishing cline of melanic peppered moths](https://pmc.ncbi.nlm.nih.gov/articles/PMC2571026/) (2008).
- **The history:** [Peppered moth evolution](https://en.wikipedia.org/wiki/Peppered_moth_evolution) on Wikipedia.

**Next:** [From shrew to blue whale](from_shrew_to_whale.md)
