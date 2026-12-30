# A billion bacteria

**One bacterium splits in two. Those two split again, and so on. When are there a billion? And why isn't the whole Earth covered with them?**

![One bacterium becomes 2, 4, 8 and 16 in 80 minutes](bacteria.svg)

- **Level:** 1, from about 13 years old
- **Biology:** how bacteria grow, and what stops them
- **Java:** a `while` loop, your own methods and a chart
- **You get:** an empty file

Do [How many blood cells do you make every second?](blood_cells.md) first, if you have never used DJUnits.

## The biology: two by two

Bacteria don't lay eggs or have babies. One bacterium grows, and splits into two that are the same. If it's warm and there is plenty of food, some kinds do that every 20 minutes. One of them is *E. coli*, which lives in your gut. Most kinds of it are harmless.

Antonie van Leeuwenhoek was the first person who saw bacteria. In 1683, he wrote about the ones that he found between his own teeth.

**Guess first:** suppose that the bacteria never stop doubling. When are they together as heavy as the whole Earth: after **two days**, **two months** or **two years**?

## Step 1: a billion

Write a program that starts with 1 bacterium, and doubles it every 20 minutes. How long does it take until there are a billion (1,000,000,000)?

Work in `src/main/java/jquanta/biology/exercises/level1/BillionBacteria.java`.

<details>
<summary>Hint: which loop?</summary>

You don't know how many times you have to double, so a `while` loop fits: *while* there are less than a billion, double them and add 20 minutes.

```java
double bacteria = 1;
Duration time = Duration.ZERO;

while (bacteria < 1e9) {
    // double the bacteria, and add 20 minutes
}
```

`1e9` is a short way to write a 1 with nine zeros.

</details>

<details>
<summary>Is your time still 0 at the end?</summary>

`time.add(...)` doesn't change `time`. It gives you a new `Duration`, so you have to keep it: `time = time.add(doubling);`

</details>

<details>
<summary>The answer</summary>

**10 hours.** It takes only 30 doublings. If you go to bed with one, you can wake up with millions.

</details>

## Step 2: heavier than the Earth

One bacterium weighs about a millionth of a millionth of a gram: `new Mass(1e-12, Mass.Unit.g)`.

Change your program, so that it doubles a `Mass` instead of a number. Make a method that tells you when the bacteria are as heavy as something else. You can compare two masses with `mass.lt(goal)`, which means *less than*.

1. How much do a billion bacteria weigh?
2. When are they as heavy as you?
3. When are they as heavy as the Earth? It has a mass of 5.97 × 10²⁴ kg, which you write as `5.97e24`.

<details>
<summary>The answer</summary>

1. Only 1 milligram.
2. After less than 19 hours.
3. After a bit more than **44 hours**. That is less than **two days**! How close was your guess?

From one to a billion takes 10 hours, and from you to the whole Earth takes only 26 hours more. Every doubling adds as much as everything before it. This is called *exponential growth*.

</details>

The Earth is still here, and there have been bacteria for billions of years. So something in this program can't be right. What?

## Step 3: the food runs out

Bacteria need food. Put one bacterium in a tube with 10 milliliters of broth. There is room and food for about a billion bacteria in each milliliter. So the tube is full with 10 billion, which weigh 10 milligrams.

With plenty of food, all of them split. When the tube is half full, only half of them manage to split. When it's full, none of them do:

**growth in 20 minutes = mass × (1 − mass ÷ mass of a full tube)**

Draw the mass from 0 to 16 hours with `SimpleChart`. What shape do you expect?

<details>
<summary>How do you draw a chart?</summary>

```java
SimpleChart chart = new SimpleChart("Bacteria in a tube");
chart.setXAxis("Time", Duration.Unit.h);
chart.setYAxis("Mass", Mass.Unit.mg);

// and in your loop:
chart.addPoint("With a tube of food", time, mass);

// and after your loop:
chart.show();
```

It needs `import jquanta.common.charts.SimpleChart;` at the top of your file.

</details>

<details>
<summary>Hint: the formula in Java</summary>

```java
double foodLeft = 1 - mass.divide(fullTube).si;
Mass growth = mass.scaleBy(foodLeft);
```

A mass divided by a mass is a plain number. `.si` gives you that number.

</details>

<details>
<summary>What the chart should look like</summary>

![A line that is flat for 8 hours, then goes up steeply, and is flat again after 12 hours](bacteria_chart.png)

For 8 hours, it looks as if nothing happens. Then it goes very fast, and after 12 hours the tube is full. Biologists call this an *S-curve*. You see it everywhere in nature: yeast in dough, rabbits on an island, and duckweed on a pond.

</details>

Look at 8 hours. The tube seems empty. But how many bacteria are in it already?

<details>
<summary>The answer</summary>

Almost 17 million. You just can't see them in the chart, because they weigh so little. That is why food can look perfectly fine, and still make you ill.

</details>

## Step 4: why you have a fridge

There are 1000 bacteria on a piece of chicken. You leave it on a warm table for 4 hours. How many are there then?

In a fridge, bacteria grow much more slowly. Suppose that they need 10 hours to double instead of 20 minutes. How many are there after the same 4 hours?

<details>
<summary>Hint: less than one doubling</summary>

4 hours is less than half a doubling in the fridge, so a loop doesn't work. `Math.pow(2, 3)` is 2 × 2 × 2, so three doublings. It also works with a number that is not whole, such as `Math.pow(2, 0.4)`.

</details>

<details>
<summary>The answer</summary>

- On the table: about **4 million**.
- In the fridge: about **1300**.

A fridge doesn't kill bacteria. It only slows them down. Heating the chicken well does kill them.

</details>

## How sure is this?

- **Exact:** 30 doublings make a billion, and 30 times 20 minutes is 10 hours.
- **From real sources:** the 20 minutes, the mass of one bacterium, a billion in a milliliter, and the mass of the Earth. But 20 minutes is about the fastest that *E. coli* can do, in a laboratory with the best food. In nature, it's nearly always slower.
- **Our choice:** 1000 bacteria on the chicken, and 10 hours to double in the fridge. It depends on the kind of bacterium.

**Left out:**

- Real bacteria need some time before they start to grow.
- Many of them die when the food is gone.

So your times can be hours or even days off. But the most important answer doesn't depend on any of that: something that keeps doubling always runs into a limit.

## Extra challenges

**An antibiotic** kills 999 of every 1000 bacteria in a patient. How long does it take until there are as many as before? So why is one pill not enough?

<details>
<summary>The answer</summary>

After 10 doublings, so **3 hours and 20 minutes**. The last few bacteria are enough to start all over again. With the next pills, you kill the ones that are left before they can do that.

</details>

**Twice as much food.** Use a tube of 20 milliliters instead of 10. How much longer can the bacteria grow? What do you think?

<details>
<summary>The answer</summary>

Only **20 minutes** longer. The small tube is half full after 11 hours, and the large one after 11 hours and 20 minutes. Twice as much food is just one more doubling.

</details>

**The last day.** A pond is covered by duckweed that doubles every day. After 30 days, the pond is full. When was it half full?

<details>
<summary>The answer</summary>

On **day 29**. Go back one day, and you halve it. On day 25, only 3% was covered. Would you have been worried on that day?

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **20 minutes:** [Escherichia coli](https://en.wikipedia.org/wiki/Escherichia_coli) on Wikipedia.
- **The mass of one bacterium:** [BioNumbers](https://bionumbers.hms.harvard.edu/bionumber.aspx?id=101789), a rule of thumb.
- **A billion in a milliliter:** [BioNumbers](https://bionumbers.hms.harvard.edu/bionumber.aspx?id=108441), measured in a full tube of another bacterium, *Bacillus subtilis*.
- **How they start slowly, and die at the end:** [Bacterial growth](https://en.wikipedia.org/wiki/Bacterial_growth) on Wikipedia.
- **The bacteria between his teeth:** [Antonie van Leeuwenhoek](https://en.wikipedia.org/wiki/Antonie_van_Leeuwenhoek) on Wikipedia.
- **The mass of the Earth:** [Earth mass](https://en.wikipedia.org/wiki/Earth_mass) on Wikipedia.

## Go on in JQuanta Health

You know how fast something grows if it doubles again and again. In [JQuanta Health](https://jquanta.dev/health/), you find out what stops it:

- [How does measles go through a school?](https://jquanta.dev/health/exercises/docs/level-2/1_measles_at_school/measles_at_school.html): a virus jumps from one student to the next. How many must be vaccinated before it can't go on?
- [How do bacteria beat an antibiotic?](https://jquanta.dev/health/exercises/docs/level-3/2_bacteria_that_beat_a_drug/bacteria_that_beat_a_drug.html): your billion bacteria get a drug, and a few of them survive.
- [Why don't you take three pills at once?](https://jquanta.dev/health/exercises/docs/level-1/2_three_pills_at_once/three_pills_at_once.html): this one is level 1 too, and it halves instead of doubles.

**Next:** [Why do you have a heart?](why_do_you_have_a_heart.md)
