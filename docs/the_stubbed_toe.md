# When do you feel your toe?

**You hit your toe against the table. First you feel the bump, and only then the pain. Why doesn't it all come at once?**

![From toe to brain: the touch arrives first, then the sharp pain, and last the dull pain](toe.svg)

- **Level:** 1, from about 13 years old
- **Biology:** nerves, touch and pain
- **Java:** an `enum` with a value, and a loop
- **You get:** an empty file

Do [How many blood cells do you make every second?](blood_cells.md) first, if you have never used DJUnits.

Guess first, and write it down: how long does it take until your brain knows that you hit your toe?

## The biology: messages with a speed

You don't feel with your toe, but with your brain. Your toe only sends a message, through a *nerve*. For a long time, people thought that such a message arrives immediately. In 1849, Hermann von Helmholtz measured it in the leg of a frog, and it did take time.

Your skin has different nerves for different messages. Every kind has its own speed:

| Nerve for | Speed | Measured |
|---|---|---|
| touch | 50 m/s | 33 to 75 m/s |
| sharp pain | 15 m/s | 5 to 30 m/s |
| dull pain | 1 m/s | 0.5 to 2 m/s |

The fast ones are thicker, and have a layer around them, like the plastic around an electric wire. That layer is called *myelin*.

## Step 1: the bump

It's about 1.5 meters from your toe to your brain. How long is the message for *touch* on its way?

Work in `src/main/java/jquanta/biology/exercises/level1/StubbedToe.java`. Make a method that calculates the time, because you will need it again and again.

<details>
<summary>Hint</summary>

Suppose you ride 30 kilometers at 15 kilometers per hour. How long does that take? What did you do with the two numbers?

In Java, a `Length` divided by a `Speed` is a `Duration`.

</details>

<details>
<summary>The answer</summary>

0.03 seconds. You don't notice that.

</details>

## Step 2: the pain

Now calculate it for all three nerves. There are exactly three kinds, so an `enum` fits. In Java, every value of an `enum` can have its own data, such as a speed:

```java
enum Nerve {
    TOUCH(50), SHARP_PAIN(15), DULL_PAIN(1);

    final Speed speed;

    Nerve(double metersPerSecond) {
        speed = new Speed(metersPerSecond, Speed.Unit.m_s);
    }
}
```

Your method can now ask for a `Nerve` instead of a speed. Then nobody can forget which speed belongs to which nerve. With `Nerve.values()`, you get all of them in a loop.

<details>
<summary>Hint: a loop over all nerves</summary>

```java
for (Nerve nerve : Nerve.values()) {
    System.out.println(nerve + ": " + travelTime(toeToBrain, nerve));
}
```

</details>

<details>
<summary>The answer</summary>

| Message | Arrives after |
|---|---|
| touch | 0.03 seconds |
| sharp pain | 0.1 seconds |
| dull pain | **1.5 seconds** |

So you know that you hit something, long before it really starts to hurt. The next time it happens, you have more than a second to think: here it comes!

</details>

## Step 3: a mouse, a giraffe and a whale

How long are these messages on their way in a mouse (0.1 meters), a giraffe (5 meters) and a blue whale (30 meters)? Draw *touch* and *sharp pain* for distances from 0 to 30 meters with `SimpleChart`.

<details>
<summary>The answer</summary>

| | Touch | Sharp pain | Dull pain |
|---|---|---|---|
| Mouse | 0.002 s | 0.007 s | 0.1 s |
| Giraffe | 0.1 s | 0.3 s | 5 s |
| Blue whale | 0.6 s | 2 s | **30 s** |

If something bites a whale in its tail, the whale knows it after 0.6 seconds. But the dull pain only comes half a minute later!

</details>

<details>
<summary>What the chart should look like</summary>

![Two straight lines. At 30 meters, touch takes 0.6 seconds and sharp pain 2 seconds](toe_chart.png)

</details>

## Step 4: where does the time go?

Try this with your class or your family. Stand in a circle, hold hands, and close your eyes. One person starts a stopwatch, and squeezes the hand of their neighbor. Who feels a squeeze, squeezes the next hand. Stop the watch when the squeeze is back.

Suppose that 20 people need 5 seconds. The message goes from one hand to the brain, and back to the other hand: about 1.6 meters.

1. How long does one person need?
2. Which part of that time is the message in their nerves, at 50 m/s?

<details>
<summary>The answer</summary>

1. 0.25 seconds.
2. 0.032 seconds. That is only 13%.

Most of the time is not for traveling. Your skin must notice the squeeze, your brain must understand it and decide, and your muscles must start to move.

</details>

Do it again a few times. Do you get faster? Which part can get faster, do you think?

## How sure is this?

The speeds in your program are somewhere in the middle of what scientists measured. With the slowest and the fastest nerves, the dull pain takes between 0.75 and 3 seconds. And no two people are the same.

The animals are a guess as well: we used the speeds of a human for all of them.

## Extra challenges

- **A hot pan.** If you touch something very hot, you pull your hand back before you feel it. The message doesn't go to your brain first, but only to the nerves in your back: say 0.8 meters at 15 m/s, and then 0.6 meters back to your muscles at 50 m/s. How long is it on its way?
- **No myelin.** Suppose that your touch nerves were as slow as the ones for dull pain. A ball flies at 10 m/s, and touches your hand. How far is it when you feel it?
- **Your own numbers.** Measure the distance from your toe to your head, and the time of your own circle.

## Where the numbers come from

- **The speeds:** [a table of nerves and pain](https://pmc.ncbi.nlm.nih.gov/articles/PMC10380260/table/ijms-24-11825-t001) (2023).
- **The toe:** [Neuroscience for Kids](https://staff.washington.edu/chudler/cv.html), and [first and second pain](https://pressbooks.uiowa.edu/inb/chapter/pain-2) at the University of Iowa.
- **The layer around a nerve:** [Myelin](https://en.wikipedia.org/wiki/Myelin) on Wikipedia.
- **The frog:** [Hermann von Helmholtz](https://en.wikipedia.org/wiki/Hermann_von_Helmholtz) on Wikipedia.
- **The whale:** [Blue whale](https://en.wikipedia.org/wiki/Blue_whale) on Wikipedia.

**Next:** [How does a giraffe get blood to its head?](the_giraffe.md)
