# Why do you have a heart?

**Oxygen can travel through your body by itself. So why does your heart work day and night, even when you sleep?**

![On the left, an oxygen molecule wanders around on its way to your toes. On the right, your heart pumps blood straight to them](heart.svg)

- **Level:** 1, from about 13 years old
- **Biology:** cells, oxygen, and why animals have the shape they have
- **Java:** a loop in a loop, chance, and your own methods
- **You get:** an empty file

It helps if you have made a simulation before, such as [The big drop](https://jquanta.dev/physics/exercises/docs/level-1/3_the_big_drop/the_big_drop.html) in JQuanta Physics.

## The biology: a molecule without a plan

Every cell in your body needs oxygen. You breathe it in, and it has to get from your lungs to your toes, about 1 meter away.

In water, every molecule is bumped by its neighbors, all the time and from all sides. So an oxygen molecule moves, but without a plan: a bit to the left, a bit to the right, a bit back again. This wandering is called *diffusion*. You are mostly water, so it happens in you as well.

You can see it at home. Let a glass of water stand until it doesn't move anymore, and carefully put in one drop of ink or food coloring. Leave it alone, and look again after an hour. Then do the same with a second glass, and stir.

**Guess first:** how long would oxygen need from your lungs to your toes if your blood stood still: about **a day**, **a month** or **10 years**?

## Step 1: let it wander

Make it a game of heads or tails. The molecule starts at 0. Every turn, you toss a coin: heads is one step to the right, tails is one step to the left. For oxygen in water, these numbers fit well:

- one step is 1 micrometer (`Length.Unit.mum`), which is a thousandth of a millimeter
- one step takes 0.2 milliseconds (`Duration.Unit.ms`)

Let a molecule take 100 steps. How far is it from the start? Run your program a few times. Every time, the answer is different!

So one molecule tells you nothing. Let 10,000 molecules wander, and calculate how far they are from the start *on average*. Left or right doesn't matter, only how far.

<details>
<summary>Hint: how do you toss a coin in Java?</summary>

```java
Random random = new Random();

if (random.nextBoolean()) {
    place = place.add(STEP);
} else {
    place = place.subtract(STEP);
}
```

</details>

<details>
<summary>Is your average almost 0?</summary>

Half of the molecules are on the left, at a place below 0. They cancel the ones on the right. `place.abs()` gives you the distance without the minus.

</details>

<details>
<summary>The answer</summary>

About 8 micrometers. 100 steps, and it only gets as far as 8 steps in a straight line! Most steps undo each other.

</details>

Now the important question. What do you think happens with 400 steps, four times as many? And with 1600?

<details>
<summary>The answer</summary>

| Steps | Time | Distance |
|---|---|---|
| 100 | 20 ms | 8 micrometers |
| 400 | 80 ms | 16 micrometers |
| 1600 | 320 ms | 32 micrometers |

Four times as many steps bring you only **twice** as far. You have just discovered the law of diffusion, with nothing but a coin.

</details>

## Step 2: to your toes

Turn it around: to get twice as far, a molecule needs four times as long. Three times as far takes nine times as long. Do you see the rule?

Write a method that tells you how long oxygen wanders to get somewhere. You know one answer already: 8 micrometers takes 20 milliseconds. How long does it take to cross:

1. a cell of 10 micrometers
2. a layer of 1 millimeter, about as thick as a coin
3. 1 centimeter
4. the whole way to your toes, 1 meter

Don't simulate the last one. Your computer would be busy for a very long time!

<details>
<summary>Hint: how do you use the rule?</summary>

How many times as far is it as 8 micrometers? Call that number `times`. Then it takes `times × times` as long as 20 milliseconds. `distance.divide(otherDistance).si()` gives you that number.

</details>

<details>
<summary>The answer</summary>

| Distance | Time |
|---|---|
| 10 micrometers | 0.03 seconds |
| 1 millimeter | 5 minutes |
| 1 centimeter | 9 hours |
| 1 meter | **10 years** |

If you are 13 now, the oxygen that set off when you were 3 would be arriving in your toes just about now. How close was your guess?

</details>

So wandering is perfect inside a cell, and hopeless for a whole body.

## Step 3: your heart

Put two fingers on your wrist or your neck, and find your pulse. How many seconds do 30 beats take? Sit still for a few minutes first.

The heart of an adult pumps about 70 milliliters with every beat, and an adult has about 5 liters of blood.

1. How many liters does that heart pump in a minute, if it beats as fast as yours?
2. How long does the blood need, on average, to go around once?
3. How many liters is that in a day?

You don't need a formula for this. Look at what you have, a volume and a time, and at what you want to know. Java refuses the combinations that make no sense.

<details>
<summary>Hint: from beats to liters per minute</summary>

How long does *one* beat take? In that time, the heart pumps 70 milliliters. A volume divided by a duration is a `FlowVolume`, and you can print it with `FlowVolume.Unit.L_min`.

</details>

<details>
<summary>The answer</summary>

For 30 beats in 26 seconds:

1. 4.8 liters per minute.
2. About 1 minute. A volume divided by a flow is a duration.
3. About 7000 liters. So all your blood goes around about 1400 times a day.

Your own heart is smaller, but you also have less blood. So for you it's about a minute as well.

</details>

From 10 years to 1 minute: that is why you have a heart.

Now run up and down the stairs, and measure again. What does your heart do, and why?

## Step 4: animals without a heart

A flatworm has no heart and no blood. Oxygen just wanders in through its skin, from all sides. Some flatworms are as long as your finger, but they are very thin: usually not more than about half a millimeter.

1. How long does oxygen need to reach the middle of a flatworm that is 0.5 millimeters thick?
2. Suppose there was a round animal without a heart, as big as a grapefruit: 10 centimeters thick. How long does oxygen need to reach its middle?

<details>
<summary>The answer</summary>

1. 20 seconds. It's only a quarter of a millimeter to the middle.
2. 9 days. Its cells would have died long before that.

So a flatworm isn't flat by accident. **Without a heart, you have to be very small or very flat.** And every big animal needs something that pumps.

In real life it's even harder than in your program, because the cells along the way use up the oxygen before it reaches the middle.

</details>

## Step 5: the last little bit

Your blood doesn't touch your cells. It stays in its vessels, and the oxygen has to wander the last bit by itself. The thinnest vessels are called *capillaries*, and almost every cell in your body is within 0.05 to 0.1 millimeters of one.

How long does the oxygen need for that last bit? And what if your capillaries were 1 millimeter away?

<details>
<summary>The answer</summary>

1 to 3 seconds. From 1 millimeter away, it would be 5 minutes. A cell that works hard can't wait that long.

So your body uses both: **your heart for the long way, and wandering for the last little bit.** That is why you have so many capillaries.

</details>

August Krogh, a scientist in Copenhagen, wanted to know how your muscles get more oxygen when you move. His answer: most capillaries in a muscle are closed while you rest, and they open when you start to work. In 1920, he received the Nobel Prize for it.

Today, scientists can look much better. They see that blood flows through most of the capillaries all the time, even when you rest. So a part of his answer was wrong, and later scientists found out. That is how science works, even with a Nobel Prize.

## How sure is this?

- **By chance:** your molecules toss a coin, so every run gives a slightly different distance.
- **From real sources:** how fast oxygen wanders, how much a heart pumps, how thick a flatworm is, and how far your cells are from a capillary.
- **Our choice:** 1 meter from your lungs to your toes, and round numbers for the steps.

**Left out:**

- Oxygen wanders faster in one part of your body than in another.
- The cells along the way use up the oxygen before it arrives.

So 10 years could also be 7 years. But that doesn't matter here: you can't wait for it. In biology, an answer that is roughly right often tells you enough.

## Extra challenges

**The elephant and the mouse.** The heart of an elephant beats about 30 times a minute, and that of a mouse about 600 times. Look up how old they get. How many times does each heart beat in a whole life? And yours?

<details>
<summary>The answer</summary>

| | Beats in a minute | Years | Beats in a life |
|---|---|---|---|
| Mouse | 600 | 2.5 | 0.8 billion |
| Elephant | 30 | 65 | 1.0 billion |
| You | 70 | 80 | **2.9 billion** |

The mouse and the elephant get almost the same number! You get about three times as many. In [From shrew to blue whale](from_shrew_to_whale.md) you find out more about this.

</details>

**Three directions.** Your molecule only goes left and right. Let it go up, down, forward and backward as well. Does "four times as long is twice as far" still hold?

<details>
<summary>Hint: how far is that, with three directions?</summary>

Keep three numbers: left or right, forward or backward, and up or down. Then the distance is `Math.sqrt(x * x + y * y + z * z)`.

</details>

<details>
<summary>The answer</summary>

**Yes.** After 100 steps, a molecule is about 9.2 micrometers from the start, and after 400 steps about 18.4. The distances are a bit different, but the rule is the same.

</details>

**A race.** How far must two places be apart before it's faster to go with the blood than to wander? Blood flows through a capillary at about 0.3 millimeters per second.

<details>
<summary>The answer</summary>

About **11 micrometers**, about as wide as one cell. For anything shorter, wandering wins. For anything longer, the blood wins, and the longer the way, the more it wins.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **How fast oxygen wanders:** 2.6 billionths of a square meter per second in [water of 37 °C](https://pmc.ncbi.nlm.nih.gov/articles/PMC6187926/), and 3.6 in the [liver of a rat](https://bionumbers.hms.harvard.edu/bionumber.aspx?id=115125). The steps in this exercise fit 2.5.
- **The heart:** [Human Physiology](https://iu.pressbooks.pub/humanphys/chapter/cardiac-output/), Indiana University.
- **The flatworm:** it has [no heart and no blood](https://en.wikipedia.org/wiki/Flatworm), and its thickness comes from a [lecture](https://www.math.fsu.edu/~mesterto/Courses/MAC2311/Notes/Lecture15.pdf) at Florida State University.
- **The distance to a capillary:** [Molecular Biology of the Cell](https://www.ncbi.nlm.nih.gov/books/NBK26848/).
- **August Krogh:** [The Nobel Prize](https://www.nobelprize.org/prizes/medicine/1920/krogh/facts/). What scientists think today comes from [an overview by David Poole](https://pmc.ncbi.nlm.nih.gov/articles/PMC6850982/) (2019).
- **How fast blood flows in a capillary:** [Hemodynamics](https://en.wikipedia.org/wiki/Hemodynamics) on Wikipedia.
- **The animals:** [Heart rate](https://en.wikipedia.org/wiki/Heart_rate), [House mouse](https://en.wikipedia.org/wiki/House_mouse) and [Elephant](https://en.wikipedia.org/wiki/Elephant) on Wikipedia.

**Next:** [When do you feel your toe?](the_stubbed_toe.md)
