# What lives in a drop of canal water?

**Antonie van Leeuwenhoek lived in Delft, a city full of canals. He put a drop of water under his microscope, and saw that it was alive. How many bacteria are in one drop? And how large does the drop look under a microscope?**

![A drop of water, and the little animals that you see in it under a microscope that magnifies 250 times](canal_water.svg)

- **Level:** 1, from about 13 years old
- **Biology:** bacteria, single-celled animals and the first microscopes
- **Java:** methods with quantities, very large and very small numbers, and tests that check them
- **You get:** a program with all the numbers in it, and the first lines of `main`. You write the methods, and the rest of `main`.

Do [How many blood cells do you make every second?](blood_cells.md) first, if you have never used DJUnits.

## The biology: little animals

In the summer of 1674, Van Leeuwenhoek took some water from a lake, the Berkelse Meer, about two hours from Delft. In it, he saw very many little animals that moved fast in all directions. Nobody had ever seen them before.

His microscope was tiny: one small glass lens between two metal plates. The best one that we still have makes everything 275 times as large. We use 250.

Water from a canal or a lake is full of life. Here are two examples:

- **Bacteria** are very small. We use one that is 2 micrometers long and 1 micrometer wide. A *micrometer* (µm) is a thousandth of a millimeter. There are about a million of them in every milliliter of water from a lake.
- **Slipper animals** (*Paramecium*) are single cells too, but giants next to bacteria. They have the shape of the sole of a shoe, and they eat bacteria. We use one of 0.2 mm long and 0.05 mm wide.

| What | In the program | How much |
|---|---|---|
| one drop | `DROP` | 50 mm³, which is 0.05 milliliters |
| the bacteria in water | `BACTERIA_IN_WATER` | a million in every milliliter |
| a bacterium | `BACTERIUM_LONG`, `BACTERIUM_WIDE` | 2 µm and 1 µm |
| a slipper animal | `SLIPPER_LONG`, `SLIPPER_WIDE` | 0.2 mm and 0.05 mm |
| the microscope | `MICROSCOPE` | 250 times as large |
| the smallest thing that you can see without it | `SMALLEST_YOU_SEE` | 0.07 mm |

## Numbers that know what they are

| In Java | What you get |
|---|---|
| `density.multiply(volume)` | a `Dimensionless`: how many there are in this volume. `.si` gives you the `double` |
| `length.multiply(length)` | an `Area` |
| `length.multiply(area)` | a `Volume` |
| `volume.divide(volume)` | a `Dimensionless`: how many times it fits |
| `length.scaleBy(3)` | a `Length` that is 3 times as long |
| `length.format(Length.Unit.mm)` | a text with the length in millimeters. A micrometer is `Length.Unit.mum` |

`BACTERIA_IN_WATER` is a `VolumetricObjectDensity`: things in a volume.

**Guess first:** which part of the drop do the bacteria fill: **about half**, **about a thousandth**, or **less than a hundred-thousandth**?

## Step 1: count the bacteria

Open `src/main/java/jquanta/biology/exercises/level1/CanalWater.java`, and run `main`. It says that there are 0.0 bacteria, because `numberIn` is not finished.

Finish `numberIn`: how many there are in this much water.

Is it right? Open `CanalWaterTest`, remove the line with `@Disabled` above the test of step 1, and run it.

<details>
<summary>The answer</summary>

```java
return density.multiply(water).si;
```

**50,000 bacteria**, in a single drop. That is as many as the people in a small city.

</details>

## Step 2: is the drop full?

50,000 sounds like a crowd. How many bacteria *could* fit in the drop?

1. Finish `boxAround`. Put the bacterium in a little box: as long as the bacterium, as wide as the bacterium, and just as high as it is wide. What is the volume of the box?
2. Finish `howManyFit`: how many of these boxes fit in a volume.
3. In `main`, print how many bacteria fit in the drop, and how many slipper animals.
4. Which part of the drop do the 50,000 real bacteria take?

<details>
<summary>Hint: the volume of a box</summary>

Length × width × height, and here the height is the width again. In Java, a `Length` times a `Length` is an `Area`. And a `Length` times an `Area` is a `Volume`.

</details>

<details>
<summary>The answer</summary>

```java
return length.multiply(width.multiply(width));
```

```java
return whole.divide(box).si;
```

- **Bacteria that fit:** 25 billion.
- **Slipper animals that fit:** 100,000.
- **The real bacteria:** 50,000 of the 25 billion places are taken. That is only 1 in 500,000, so **less than a hundred-thousandth**.

So the drop is almost empty! For a bacterium, the drop is a sea with somebody else far away.

And 250,000 bacteria fit in the box of one slipper animal. It is a giant.

</details>

## Step 3: 250 times as large

Now put the drop under the microscope. Finish `magnified`, and use it for:

1. the width of the whole drop. The method `widthOfDrop` is already finished.
2. the length of a bacterium.
3. the length of a slipper animal.

You can see things of 0.07 mm without a microscope. What is the smallest thing that you can see *with* it?

<details>
<summary>Hint: the smallest thing</summary>

It looks 250 times as large as it is. So it is 250 times as small as it looks: `scaleBy(1 / MICROSCOPE)`.

</details>

<details>
<summary>The answer</summary>

```java
return real.scaleBy(times);
```

- **The drop** is 4.6 mm wide, and looks **1.14 meters** wide. You only see a small part of it at once.
- **A bacterium** looks half a millimeter long. That is a tiny speck, but you can see it.
- **A slipper animal** looks 5 cm long. Now you can see what it does.
- **The smallest thing** is 0.28 µm. So a bacterium of 2 µm is large enough to see.

Without a microscope, a slipper animal of 0.2 mm is just a little dot. No wonder that nobody had seen the bacteria.

</details>

## Step 4: his own calculation

Van Leeuwenhoek wanted to know *how small* his animals were. He had no ruler for that, so he compared them with a grain of sand. In 1680, he wrote about three kinds:

- **the large ones:** a grain of sand is 12 times as wide.
- **the middle ones:** a large one is 4 times as wide as a middle one.
- **the small ones:** a middle one is 10 times as wide as a small one.

How many small ones are as big as one grain of sand? What do you think? Then finish `fitInside`, and multiply the three answers.

<details>
<summary>Hint: 12 times as wide is not 12 times as big</summary>

Think of a cube of sugar. If a cube is 2 times as wide, it's also 2 times as long and 2 times as high. So 2 × 2 × 2 = 8 small cubes fit in it. It works the same for balls and for grains of sand.

</details>

<details>
<summary>The answer</summary>

```java
return timesAsWide * timesAsWide * timesAsWide;
```

| | In one grain of sand |
|---|---|
| Large ones | 1,728 |
| Middle ones | 110,592 |
| Small ones | **110,592,000** |

These are the numbers that Van Leeuwenhoek found too. He wrote: more than 110 million. He did it without a computer. And he wasn't a professor: he had learned to sell cloth.

You can also do it at once: the grain of sand is 12 × 4 × 10 = 480 times as wide as a small one.

</details>

## Step 5: did anybody believe him?

In 1677, he wrote to London that there were 1,000,000 living creatures in one drop of water. How many times as many is that as in your drop?

<details>
<summary>The answer</summary>

20 times as many: 1,000,000 against 50,000.

That doesn't mean that he was wrong. We don't know how large his drop was, and which water it came from. Water that stands for a few days with something rotting in it has far more bacteria than a canal. Try it with `numberIn`: with 20 million in each milliliter, you get his number.

</details>

He had really calculated 2,730,000. He wrote a lower number on purpose. Why do you think he did that?

<details>
<summary>A reason</summary>

Nobody had ever seen these animals, so a million was already hard to believe. If you want people to believe you, it's better to say too little than too much.

</details>

## How sure is this?

- **Exact:** the calculation with the grain of sand. You found the same numbers as Van Leeuwenhoek.
- **From real sources:** about a million bacteria in every milliliter. That is an average for all lakes and rivers. In a dirty canal it can be much more, and in clean water less.
- **Our choice:** a drop of 50 mm³, the size of the bacterium, and the size of the slipper animal (they are 0.06 to 0.3 mm long). Many bacteria in lakes are smaller than ours.

**Left out:**

- Cells are not boxes. Balls and sausages leave holes between them, so fewer than 25 billion would really fit.
- Water also holds algae, viruses and other small life.
- A sharp image needs more than magnification. A bad lens makes everything large *and* blurry. That is why his lenses were so special.

So 50,000 could also be 5,000 or 500,000. But even then, the drop is almost empty.

## Extra challenges

**How long until it's full?** Suppose that the 50,000 bacteria double every 20 minutes, as in [A billion bacteria](a_billion_bacteria.md). When is the drop full? And why does that never happen?

<details>
<summary>The answer</summary>

After 19 doublings, so **6 hours and 20 minutes**. But there is far too little food in the water for that many. And slipper animals eat them all day long.

</details>

**All of the canal.** Take 100 meters of a canal, 10 meters wide and 1.5 meters deep. How many bacteria live in it? Are there more of them than people on Earth?

<details>
<summary>The answer</summary>

1500 cubic meters of water, with **1.5 × 10¹⁵** bacteria. That is almost 190,000 for every person on Earth, in one piece of one canal.

</details>

**How wide is his smallest animal?** Suppose that his grain of sand was 0.5 mm wide. How wide were the small ones, in micrometers? Were they bacteria?

<details>
<summary>The answer</summary>

0.5 mm divided by 480 is **1 micrometer**. That is just as wide as the bacterium in your program. So yes, they probably were.

</details>

Never drink water from a canal, and wash your hands after you touch it.

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The lake in 1674:** [Perhaps will to many seem incredible](https://lensonleeuwenhoek.net/node/7155) on Lens on Leeuwenhoek.
- **The grain of sand, the million and the 2,730,000:** [Counting the little animals](https://lensonleeuwenhoek.net/node/6443) on Lens on Leeuwenhoek, about his letters of 1677 and 1680.
- **His microscopes, and the cloth:** [Antonie van Leeuwenhoek](https://en.wikipedia.org/wiki/Antonie_van_Leeuwenhoek) on Wikipedia.
- **A million bacteria in a milliliter:** [BioNumbers](https://bionumbers.hms.harvard.edu/bionumber.aspx?id=108497), from a study by William Whitman and others (1998).
- **The slipper animal:** [Paramecium](https://en.wikipedia.org/wiki/Paramecium) on Wikipedia.
- **One drop:** [Drop (unit)](https://en.wikipedia.org/wiki/Drop_(unit)) on Wikipedia.
- **The smallest thing that you can see:** [Naked eye](https://en.wikipedia.org/wiki/Naked_eye) on Wikipedia. It gives an angle. If you hold something 25 centimeters from your eye, that angle is about 0.07 mm.

**Next:** [How does a giraffe get blood to its head?](the_giraffe.md)
