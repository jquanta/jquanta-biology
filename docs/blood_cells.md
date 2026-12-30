# How many blood cells do you make every second?

**Your blood looks the same every day. But your blood cells wear out, and your body makes new ones all day and all night. How many every second?**

![Red blood cells in a blood vessel](blood_cells.svg)

- **Level:** 1, from about 13 years old
- **Biology:** red blood cells, and how your body replaces them
- **Java:** variables, methods and `return`
- **You get:** a program that is almost finished. Only the calculations are missing.

## The biology: cells that wear out

Your blood is red because of its red blood cells. They pick up oxygen in your lungs, and bring it to the rest of your body.

A red blood cell works hard. Every minute, it goes around your whole body once. After about 120 days it is worn out, and your body takes it apart and uses the pieces again. So you need new ones all the time. They are made inside your bones, in the *bone marrow*.

In every cubic millimeter of blood, there are about 5 million red blood cells. That is a drop as big as the head of a pin.

## Numbers that know what they are

In this program, a number is not just a number. `Volume` is an amount of blood, and `Duration` is a time. You can calculate with them, and Java knows what the answer is:

| In Java | What you get |
|---|---|
| `cellsInBlood.multiply(volume)` | a `Dimensionless`: a plain number, such as a number of cells |
| `number.divide(duration)` | a `Frequency`: how many per second |
| `number.divide(frequency)` | a `Duration` |
| `mass.divide(density)` | a `Volume` |
| `length.scaleBy(3)` | a `Length` that is 3 times as long |

## Before you start

Is Java not on your computer yet? Then do [Getting started](https://jquanta.dev/docs/getting_started.html) first.

1. Open `src/main/java/jquanta/biology/exercises/level1/BloodCells.java` in IntelliJ.
2. Click the green triangle next to `main` to run it.

You see `null` five times. `null` means "nothing": the methods don't calculate anything yet. That is your job.

There is also a file with tests: `src/test/java/jquanta/biology/exercises/level1/BloodCellsTest.java`. A test checks whether your method gives the right answer. The tests are still switched off.

**Guess first:** how many new red blood cells do you make every second: about **a thousand**, **two million** or **a billion**?

## Step 1: count your cells

An adult has about 5 liters of blood. How many red blood cells is that?

1. In `BloodCellsTest`, remove the line `@Disabled("Step 1: remove this line")`.
2. Run the test with the green triangle next to `testNumberOfCells`. It turns red, because the method is not finished.
3. In `BloodCells`, find the method `numberOfCells`. Replace `return null; // TODO` with the right calculation.
4. Run the test again. Is it green? Then run `main`.

<details>
<summary>Hint</summary>

You know how many cells there are in a bit of blood, and you know how much blood there is. Look in the table above.

</details>

<details>
<summary>The answer</summary>

`return cellsInBlood.multiply(blood);`

The program says `2.5E+13`. That is how computers write 2.5 with the dot moved 13 places to the right: 25,000,000,000,000, or 25 trillion. It's about 3000 times as many as there are people on Earth.

</details>

## Step 2: how many new ones?

Each cell lives for 120 days. So in 120 days, your body must make all of them once. How many is that per second?

Finish `newCells`, and switch on its test.

<details>
<summary>Hint</summary>

Suppose you had 1000 cells, and each one lived for 100 seconds. How many would you need every second? What did you do with those two numbers?

</details>

<details>
<summary>The answer</summary>

`return cells.divide(lifeOfACell);`

About **2.4 million every second**. The program writes it as `2411265.432 Hz`. *Hz* means hertz: how many times per second.

How close was your guess? Your body does this day and night, and you don't notice any of it.

</details>

## Step 3: all in a line

One red blood cell is only 7 micrometers wide. That is 7 thousandths of a millimeter. Suppose you put all your cells next to each other. How long is the line?

Finish `lengthOfTheLine`, and switch on its test. You need a plain number to make a length longer: `cells.si` gives you that.

<details>
<summary>The answer</summary>

`return widthOfACell.scaleBy(cells.si);`

The program says `1.75E+14 μm`. Micrometers are not very handy here! In `main`, write `.format(Length.Unit.km)` behind the calculation, and you get kilometers:

```java
System.out.println("All cells next to each other: "
        + lengthOfTheLine(cells, widthOfACell).format(Length.Unit.km));
```

That is 175,000 kilometers: more than **four times around the Earth**, out of one body.

</details>

## Step 4: give blood

Adults can give half a liter of blood, to help somebody who is ill or had an accident. How long does it take to make that many red blood cells, at the speed of step 2?

Finish `timeToMake`, and switch on its test. Show the answer in days, with `Duration.Unit.day`.

<details>
<summary>The answer</summary>

`return cells.divide(speed);`

12 days. Do you see why? Half a liter is a tenth of your blood, and 12 days is a tenth of 120 days.

</details>

In real life, it takes about 36 days on average. Is your program wrong? What did it forget?

<details>
<summary>The answer</summary>

Your body can't stop its normal work. The other cells keep wearing out, and they need to be replaced as well. Only the *extra* cells fill the gap. Your body works a bit harder than normal, but not twice as hard.

That is why somebody who gave blood has to wait for weeks before they can do it again.

</details>

## Step 5: your own blood

You are probably not an adult with 5 liters of blood. About 7% of your mass is blood, and one liter of blood weighs 1.06 kg.

Finish `bloodOf`, and change the 50 kg in `main` into your own mass. How many liters do you have? And how many new cells do *you* make every second?

<details>
<summary>Hint</summary>

Do it in two steps. First calculate the mass of the blood. Then turn it into a volume, with a density:

```java
Density density = new Density(1060, Density.Unit.kg_m3);
```

</details>

<details>
<summary>The answer</summary>

```java
Mass blood = person.scaleBy(0.07);
return blood.divide(new Density(1060, Density.Unit.kg_m3));
```

Somebody of 50 kg has 3.3 liters of blood, and makes about 1.6 million new red blood cells every second.

</details>

Change `divide` into `multiply` in that last line. What does Java say?

<details>
<summary>The answer</summary>

It refuses: a mass times a density is not a volume. In normal Java, you would have got a number, and you would not have known that it was wrong.

</details>

## How sure is this?

- **Exact:** the calculation.
- **From real sources:** all the numbers about blood. But they are rounded, and no two people are the same. Many women have a bit less than 5 million cells per cubic millimeter, and many men a bit more. A red blood cell lives for 100 to 120 days.
- **Our choice:** a person of 50 kg in step 5.

**Left out:**

- Your body doesn't make the same number every second. If you lose blood, or live high in the mountains, it makes more.

So is it exactly 2,411,265 per second? No. "Between 2 and 3 million" is an honest answer.

## Extra challenges

**While you sleep.** How many red blood cells do you make in a night of 8 hours?

<details>
<summary>The answer</summary>

About **69 billion**. That is more than 8 times as many as there are people on Earth.

</details>

**A football field.** One red blood cell has a surface of 136 square micrometers (`Area.Unit.mum2`). How big is the surface of all your cells together? A football field is about 7000 m². Why would a red blood cell need so much surface?

<details>
<summary>The answer</summary>

3400 m², about **half a football field**. All oxygen has to go in and out through the surface of a cell. With more surface, that goes faster.

</details>

**Van Leeuwenhoek.** In 1674, he wrote that a red blood cell is 25,000 times smaller than a fine grain of sand. Suppose that he meant the volume, and that both are round balls. How wide was his grain of sand? Was it a fine one?

<details>
<summary>Hint</summary>

A ball that is twice as wide has 2 × 2 × 2 = 8 times the volume. Now you know the volume, and want the width. `Math.cbrt(8)` gives you 2.

</details>

<details>
<summary>The answer</summary>

0.2 millimeters. `Math.cbrt(25_000)` is about 29, so the grain was 29 times as wide as a cell of 7 micrometers. Fine sand is between 0.125 and 0.25 millimeters wide. So he was right!

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **Red blood cells:** how many there are, how long they live and how big they are, and what Van Leeuwenhoek wrote, come from [Red blood cell](https://en.wikipedia.org/wiki/Red_blood_cell) on Wikipedia. It also says that adults make about 2.4 million per second, the same as your program.
- **Blood:** the 5 liters, the 7% and the density come from [Blood](https://en.wikipedia.org/wiki/Blood) on Wikipedia.
- **Fine sand:** [Sand](https://en.wikipedia.org/wiki/Sand) on Wikipedia.
- **Giving blood:** the 36 days come from [Blood donation](https://en.wikipedia.org/wiki/Blood_donation) on Wikipedia.

**Next:** [A billion bacteria](a_billion_bacteria.md)
