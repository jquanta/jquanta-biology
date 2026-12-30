# Which penguin is this?

**Scientists caught 344 penguins in Antarctica, and measured their beaks, their wings and their weight. Can your program tell which species it is, from the numbers alone?**

![Three heads of penguins. The Adelie has a black head with a white ring around its eye. The chinstrap has a white face, with a thin black line under its chin. The gentoo has a white stripe over its head and a long, thin, orange beak](penguins.svg)

Near Palmer Station, in Antarctica, three kinds of penguins have their nests: Adelies, chinstraps and gentoos. They are close family. If you see one, you know at once which one it is.

Your program can't see. It only gets a line of numbers. And some of those numbers are missing.

- **Level:** 2, from about 15 years old
- **Biology:** species, differences inside a species, and males and females
- **Java:** records, lists, enums, `null`, and a rule that learns from data
- **You get:** [344 real penguins](https://github.com/jquanta/jquanta-biology/blob/master/src/main/resources/data/antarctica/palmer-station/penguins.csv), from 2007 to 2009

It helps to do [How many wolves can the Veluwe feed?](wolves_of_the_veluwe.md) first.

## The biology: three species, one coast

A *species* is a group of animals that get young together, and those young can have young again. Inside a species, no two animals are the same. There are small ones and large ones, and males are often larger than females.

So there are two kinds of differences: *between* the species, and *inside* a species. If you mix them up, you get strange answers. You will see that in step 3.

This is how the scientists worked. They looked for nests with two parents, and caught both of them when there was one egg. Then they measured four things, and let the penguin go:

| What | With what | How exact |
|---|---|---|
| Length and thickness of the beak | A caliper: a ruler that you close around something | 0.1 mm |
| Length of the flipper, the wing of a penguin | A ruler | 1 mm |
| Mass | A spring scale | 25 or 50 g |

They also took a drop of blood. From the outside, a male and a female look almost the same. The DNA in the blood tells the difference.

**Guess first:** a chinstrap and an Adelie are about equally heavy. What is the best way to tell them apart with a ruler: **the wing**, **the length of the beak** or **the thickness of the beak**?

## Step 1: who lives where?

Open `src/main/java/jquanta/biology/exercises/level2/WhichPenguin.java` and run it. You see the first five lines of the file. Look at the fourth penguin. What is strange?

1. Finish the method `count`: how many penguins of this species have their nest on this island?
2. Print it for all three species in `Species.values()`, and for all three `ISLANDS`.
3. Somebody tells you: "This penguin lives on Dream." Which species can it be? And on Torgersen?

<details>
<summary>Hint</summary>

```java
int count = 0;
for (Penguin penguin : penguins) {
    if (penguin.species() == species
            && penguin.island().equals(island)) {
        count++;
    }
}
return count;
```

</details>

<details>
<summary>The answer</summary>

| | Biscoe | Dream | Torgersen |
|---|---|---|---|
| Adelie | 44 | 56 | 52 |
| Chinstrap | 0 | 68 | 0 |
| Gentoo | 124 | 0 | 0 |

On Dream, it is an Adelie or a chinstrap. On Torgersen, all of them are Adelies.

But be careful: these are the penguins that the scientists *chose*, not all penguins that live there. A 0 means "nobody measured one here". It doesn't mean "there are none".

</details>

**Check yourself.** There are tests for your methods in `src/test/java/jquanta/biology/exercises/level2/WhichPenguinTest.java`. Remove the line with `@Disabled` above a test to switch it on.

## Step 2: a penguin without a weight

1. Finish the method `average`. It works for every number: `average(ALL, WhichPenguin::grams)` is the average mass.
2. Run it for `ALL`. Your program stops. Read the message. Which penguin did it?
3. What would be a good solution? Think about it, before you read on.
4. Finish the method `measured`. It keeps only the penguins where `isMeasured()` is true. How many are left? What is the average mass now?
5. Print the averages of the beak, the flipper and the mass for every species. Use `only(penguins, species)`.

<details>
<summary>Hint</summary>

```java
double sum = 0;
for (Penguin penguin : penguins) {
    sum += number.applyAsDouble(penguin);
}
return sum / penguins.size();
```

`WhichPenguin::grams` is a short way to write `penguin -> grams(penguin)`.

</details>

<details>
<summary>The answer</summary>

The fourth penguin has no mass: it is `null`. The scientists wrote down why: "Adult not sampled." You can't calculate with nothing, so Java stops with a `NullPointerException`. That feels bad, but it is good. A program that stops is better than a program that gives a wrong answer and says nothing.

Because what if you call a missing mass 0? Then the average is 4,177 grams, and nobody warns you that there are two penguins of 0 grams in it. Without these two, **342** penguins are left, and their average is **4,202 grams**.

| | Beak: length | Beak: thickness | Flipper | Mass |
|---|---|---|---|---|
| Adelie | 38.8 mm | 18.3 mm | 190 mm | 3,701 g |
| Chinstrap | 48.8 mm | 18.4 mm | 196 mm | 3,733 g |
| Gentoo | 47.5 mm | 15.0 mm | 217 mm | 5,076 g |

An Adelie and a chinstrap differ most in **the length of the beak**: 10 mm. The wings are only 6 mm apart, and that is not much for a wing of 19 centimeters. A gentoo is larger, has longer flippers, and a thinner beak.

</details>

## Step 3: are long beaks thicker?

You would think so. If something gets longer, it mostly gets thicker too. Let's check.

1. Finish the method `longBeaks`: the penguins with a beak that is longer than the average of the list. `shortBeaks` gives you all others.
2. Take all measured penguins. How thick are the short beaks, on average? And the long ones? `printThickness` prints it.
3. Now do the same for every species on its own. What happens?
4. Show `thicknessChart` and `beakDrawing`, and try to explain it.

<details>
<summary>Hint</summary>

```java
double average = average(penguins, WhichPenguin::beak);
List<Penguin> longBeaks = new ArrayList<>();
for (Penguin penguin : penguins) {
    if (beak(penguin) > average) {
        longBeaks.add(penguin);
    }
}
return longBeaks;
```

</details>

<details>
<summary>What the chart and the drawing should look like</summary>

![A chart with four lines, from the short beaks to the long ones. The lines of the Adelies, the chinstraps and the gentoos go up. The line of all penguins together goes down](penguin_thickness.png)

![A drawing with a dot for every penguin. The red Adelies are at the top left, the blue chinstraps at the top right, and the green gentoos lower and to the right. Every group goes up from left to right](penguin_beaks.png)

Red dots are Adelies, blue ones are chinstraps, and green ones are gentoos.

</details>

<details>
<summary>The answer</summary>

| | Short beaks | Long beaks | So a long beak is… |
|---|---|---|---|
| **All together** | 17.9 mm thick | 16.5 mm thick | thinner |
| Adelie | 18.0 mm | 18.7 mm | thicker |
| Chinstrap | 17.5 mm | 19.1 mm | thicker |
| Gentoo | 14.5 mm | 15.6 mm | thicker |

In every species, a longer beak is thicker. But all together, a longer beak is *thinner*! Nobody made a mistake. The gentoos do it: they have long and thin beaks, so they pull down the "long" group.

This is called **Simpson's paradox**. The question "are long beaks thicker?" isn't good enough. You also have to ask: "of whom?"

</details>

## Step 4: a rule that learns

Now let the program guess. The rule is simple:

1. Is the flipper long? Then it is a gentoo.
2. If not, is the beak long? Then it is a chinstrap.
3. If not, it is an Adelie.

But what is "long"? You don't have to choose. Let the program try all limits, and keep the best ones. That is *learning* from data. To be fair, it learns from the penguins of 2007 and 2008, in the list `LEARN`. Then you **test** it on the ones of 2009, in `TEST`. It has never seen those.

1. Finish the method `guess` in the record `Rule`. A flipper of exactly the limit counts as long, and so does a beak.
2. Finish the method `right`: how many penguins does a rule get right?
3. Finish the method `bestRule`. Try all flippers from 190 to 220 mm in steps of 1, and all beaks from 35 to 55 mm in steps of 0.5.
4. How many does it get right in `LEARN`, and how many in `TEST`?
5. What if you always say "Adelie"? How many are right then in `TEST`? A rule has to do better than that.
6. Print the penguins of 2009 that it gets wrong. What do you see?

<details>
<summary>Hint: guess</summary>

```java
if (flipper(penguin) >= flipperLimit) {
    return Species.GENTOO;
}
return beak(penguin) >= beakLimit
        ? Species.CHINSTRAP : Species.ADELIE;
```

</details>

<details>
<summary>Hint: the best rule</summary>

```java
Rule best = new Rule(190, 35);
for (int flipper = 190; flipper <= 220; flipper++) {
    for (double beak = 35; beak <= 55; beak += 0.5) {
        Rule rule = new Rule(flipper, beak);
        if (right(penguins, rule) > right(penguins, best)) {
            best = rule;
        }
    }
}
return best;
```

</details>

<details>
<summary>The answer</summary>

The best limits are a flipper of **206 mm** and a beak of **44.5 mm**.

| | Right in 2007 and 2008 | Right in 2009 |
|---|---|---|
| Your rule | 214 of 223: 96% | 110 of 119: 92% |
| Always "Adelie" | 99 of 223: 44% | 52 of 119: 44% |

It is normal that the test is harder. That is why you should always ask: was this tested on something new?

Of the 9 mistakes, 6 are chinstraps. Four of them have long flippers, so your rule calls them gentoos. But look at their beaks: they are more than 19 mm thick, or exactly 19. No gentoo has a beak like that. There is still something to win here.

</details>

## Step 5: a male or a female?

Males are heavier than females. So take the average mass as a limit: is a penguin heavier, then it is a male.

1. Finish the method `rightSex`. Go through `knownSex(penguins)`, because of some penguins, nobody knows the sex. The limit can be different for every penguin: `limit.applyAsDouble(penguin)`.
2. Learn one limit from `LEARN`: its average mass. How many do you get right in `TEST`?
3. Now give every species its own limit, with `limitOf`. How many do you get right?
4. Why is the difference so large? And who gets it wrong the most, if there is only one limit?

<details>
<summary>Hint</summary>

```java
int right = 0;
for (Penguin penguin : knownSex(penguins)) {
    boolean heavy = grams(penguin) > limit.applyAsDouble(penguin);
    if (penguin.sex() == (heavy ? Sex.MALE : Sex.FEMALE)) {
        right++;
    }
}
return right;
```

And this is how you use it:

```java
double limit = average(LEARN, WhichPenguin::grams);
System.out.println(rightSex(TEST, penguin -> limit));
System.out.println(rightSex(TEST,
        penguin -> limitOf(LEARN, penguin.species())));
```

</details>

<details>
<summary>The answer</summary>

| Right in 2009 | One limit of 4,197 g | A limit for every species |
|---|---|---|
| Adelie | 35 of 52 | 42 of 52 |
| Chinstrap | 14 of 24 | 21 of 24 |
| Gentoo | 21 of 41 | 39 of 41 |
| **Together** | **70 of 117: 60%** | **102 of 117: 87%** |

Almost every gentoo is heavier than 4,197 grams. So with one limit, almost every gentoo is "a male". For them, that is as good as tossing a coin. A rule for everybody together can be a bad rule for each group.

</details>

## What it means for people

The scientists did this for a good reason. To know if a penguin is a male or a female, you need blood and a laboratory. If a ruler is almost as good, you can leave more penguins alone. So they made a rule for every species, just like you.

And Simpson's paradox isn't only about beaks. Doctors once compared two ways to treat kidney stones. For small stones, treatment A was better: it helped 93% of the patients, and B helped 87%. For large stones, A was better too: 73% and 69%. But all together, B looked better: 83%, and A only 78%. Why? The doctors gave A more often to the patients with large stones, and those are harder to treat.

So if somebody shows you one average for everybody, ask what is inside.

## How sure is this?

**Can you trust these numbers?** Ask that for every file that you get:

- **Who measured them?** Three scientists, who published how they did it. You can read it yourself.
- **What is missing?** 19 numbers, of 11 penguins. Two of them weren't measured at all. Of nine others, only the sex is unknown: there was no blood, or the DNA test didn't work. We didn't fill in anything, and we didn't take any penguin out. The remarks of the scientists are in the file too.
- **Who isn't in it?** Penguins without a nest, young ones, and penguins of other places. Some nests weren't measured because of the weather. So your rule is a rule for parents near Palmer Station, in three summers.

And about the answer:

- **Exact:** the averages and the counting.
- **From real sources:** all sizes, the islands, and males and females.
- **Our choice:** two limits, and to learn from two years and test with the third one.

**Left out:**

- The file doesn't say which two penguins were a pair.
- A penguin on Torgersen is always an Adelie in this file, but your rule doesn't use that.

Your rule gets 92% right in a year that it had never seen. In another place, or with young penguins, it can be much less.

## Extra challenges

**A third limit.** A gentoo has a long flipper *and* a thin beak. Add a limit for the thickness, and let your program find the best one. Try 14 to 20 mm, in steps of 0.5.

<details>
<summary>The answer</summary>

17.5 mm. Now **115** of the 119 are right.

</details>

**The nearest neighbor.** Forget the rules. For every penguin of 2009, find the one in `LEARN` that looks most like it, and copy its species. Take the difference of all four numbers, square them, add them up, and take the root.

<details>
<summary>The answer</summary>

**106** of the 119. That is worse than your simple rule!

</details>

**A fair neighbor.** A difference of 100 grams is normal, but a difference of 100 millimeters is impossible. So the grams count much too heavily. Turn every number into one between 0, for the smallest penguin in `LEARN`, and 1, for the largest. What happens?

<details>
<summary>The answer</summary>

All **119** of the 119! The method didn't change, only the scale did. Computers that learn from data often work better if you do this first.

</details>

**All males.** What if you always say "male" in step 5? How many are right in `TEST`?

<details>
<summary>The answer</summary>

59 of 117: about **half**. So one limit for everybody, with 70, is hardly better than saying the same thing every time.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- The penguins: Kristen Gorman, Tony Williams and William Fraser, [Ecological sexual dimorphism and environmental variability within a community of Antarctic penguins](https://doi.org/10.1371/journal.pone.0090081), PLOS ONE, 2014. They measured them for the [Palmer Station Long Term Ecological Research Program](https://pallter.marine.rutgers.edu/). How they measured is in the same article.
- The file: [palmerpenguins](https://allisonhorst.github.io/palmerpenguins/), by Allison Horst, Alison Hill and Kristen Gorman. Everybody may use it (CC0). [What we changed](https://github.com/jquanta/jquanta-biology/blob/master/src/main/resources/data/antarctica/palmer-station/SOURCE.md) is next to the file.
- What they look like: Wikipedia, about the [Adelie](https://en.wikipedia.org/wiki/Ad%C3%A9lie_penguin), the [chinstrap](https://en.wikipedia.org/wiki/Chinstrap_penguin) and the [gentoo](https://en.wikipedia.org/wiki/Gentoo_penguin).
- The kidney stones: Wikipedia, [Simpson's paradox](https://en.wikipedia.org/wiki/Simpson%27s_paradox).

**Next:** [How does a hummingbird survive the night?](the_hummingbird.md)
