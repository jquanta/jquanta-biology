# How does a hummingbird survive the night?

**A hummingbird eats all day long. At night, it can't. If it's cold, its fat runs out before the sun comes up. So what does it do?**

![A hummingbird sleeps on a branch. It has 250 milligrams of fat, and must wait 10 hours for breakfast](hummingbird.svg)

- **Level:** 3, from about 17 years old
- **Biology:** body heat, energy, and *torpor*: switching yourself almost off
- **Java:** records, an enum, simulation, and rules that you can swap
- **You get:** an empty file. You design the program yourself

It helps if you have made a simulation with small steps before, such as [The big drop](https://jquanta.dev/physics/exercises/docs/level-1/3_the_big_drop/the_big_drop.html) in JQuanta Physics.

## Your hummingbird

| | |
|---|---|
| Mass | 3 g |
| Body temperature | 37 °C |
| Fat at sunset | 250 mg |
| Energy in 1 gram of fat | 37 kJ |
| Energy to make 1 gram of body 1 degree warmer | 3.5 J |
| The most heat that it can make | 0.5 W |
| The night | 10 hours |

## The biology: a tiny heater

You are almost always warmer than the air around you, so heat leaks out of your body. To stay warm, you make new heat by burning food or fat.

The bigger the difference in temperature, the more heat leaks away:

**heat lost per second = leak × (body temperature − air temperature)**

Small animals have a problem. They have a lot of skin for such a little body, and only little fat to burn. And your hummingbird weighs about as much as a 2 cent euro coin.

**Guess first:** the air is 10 °C, and your bird has a quarter of a gram of fat. How long can it stay warm: about **1 hour**, **4 hours** or **8 hours**?

## Step 1: how fast does the heat leak?

Scientists in Canada measured hummingbirds that slept in air of 20 °C. Birds that stayed warm all night burned **194 mg** of fat. Use your night of 10 hours.

1. How much power is that, in watts?
2. How much power leaks away for each degree of difference?
3. How much power does the bird need in a night of 10 °C? And how much fat is that per hour?

Work in `src/main/java/jquanta/biology/exercises/level3/HummingbirdNight.java`.

<details>
<summary>Hint: calculating with temperatures</summary>

A temperature minus a temperature is a `TemperatureDifference`. With `.si`, you get the number of degrees:

```java
Temperature body = new Temperature(37, Temperature.Unit.degC);
Temperature air = new Temperature(20, Temperature.Unit.degC);
double degrees = body.subtract(air).si;
```

DJUnits has no type for "watts per degree". You can keep the power for *one* degree in a `Power`, and scale it with `scaleBy(degrees)`.

</details>

<details>
<summary>The answer</summary>

1. 0.20 W.
2. About 0.012 W for each degree.
3. 0.32 W, which takes **31 mg** of fat per hour.

Is that right? Other scientists measured another kind of hummingbird at 10 °C. It burned about 34 mg per hour. You predicted that from a measurement in a warm room!

</details>

## Step 2: does it see the sun again?

Your bird stays warm all night, and has 250 mg of fat. Does it survive a night of 20 °C? And one of 10 °C?

<details>
<summary>The answer</summary>

- **20 °C:** yes, with 56 mg left.
- **10 °C:** no. After **8.1 hours**, the fat is gone, almost two hours before sunrise.

But real hummingbirds do survive such nights. Some live high in the mountains, where it's even colder.

</details>

## Step 3: switch off

A hummingbird has a trick. It turns its heater almost off, and lets its body get cold. This is called *torpor*. It's much deeper than sleep: the bird hardly moves, and its heart beats far more slowly.

In torpor, your bird makes only **5%** of the heat that it needs to stay warm. One hour before sunrise, it turns its heater to full power, 0.5 W, until it's 37 °C again.

Simulate a night of 10 °C, in steps of 10 seconds. The bird goes into torpor at sunset. Draw its body temperature. Does it survive?

<details>
<summary>Hint: what happens in one step?</summary>

The bird makes some heat, and loses some. If it loses more than it makes, it gets colder:

**change in temperature = (heat made − heat lost) ÷ energy for 1 degree**

It burns fat only for the heat that it *makes*.

</details>

<details>
<summary>Hint: a good design</summary>

The bird is always in one of three states, so an `enum` fits: warm, in torpor, or warming up.

A `record` can hold the bird at one moment: its state, its temperature and its fat. Then you need one method that takes a bird, and returns the bird 10 seconds later.

</details>

<details>
<summary>Hint: changing a temperature</summary>

```java
body = body.add(new TemperatureDifference(degrees, Temperature.Unit.K));
```

A *difference* of 1 kelvin is the same as a difference of 1 °C.

`SimpleChart` can't draw a `Temperature`, only a difference. So give it the difference with 0 °C.

</details>

<details>
<summary>What the chart should look like</summary>

![The temperature drops from 37 to about 11 degrees in an hour. It stays there, and goes up again in a quarter of an hour, one hour before sunrise](hummingbird_chart.png)

It survives, with 201 mg left! It burned only 49 mg, and in a warm body it would have needed 308.

Your bird cools down to 11.4 °C. Scientists measured about 13 °C in real birds, in air of 10 °C.

</details>

## Step 4: set the alarm

Warming up takes time. When must the bird start, if it wants to be warm exactly at sunrise? Let your program search.

<details>
<summary>The answer</summary>

About a quarter of an hour before sunrise.

Real birds often start 1 to 2 hours before sunrise. Can you think of a reason?

</details>

<details>
<summary>A reason</summary>

Your bird goes to full power at once, and it always knows exactly when the sun comes up. Real birds warmed up in 38 minutes on average, but it took some of them only 7, and others 92. If you are too late, you're a cold, slow bird in the daylight. So it's good to have some time left.

</details>

## Step 5: how long can you wait?

Going into torpor at sunset saves the most fat. But in summer, hummingbirds usually don't do that! They often stay warm for hours first.

Suppose that the bird stays warm until its fat drops below a limit. Only then, it goes into torpor. It still wakes up one hour before sunrise.

What is the lowest limit with which it survives a night of 10 °C?

<details>
<summary>Hint: a rule that you can swap</summary>

"Never", "at sunset" and "below a limit" are three rules for the same decision. Give the rule to your simulation. Java has a type for a question about the fat with yes or no as the answer:

```java
Predicate<Mass> never = fat -> false;
Predicate<Mass> atSunset = fat -> true;
Predicate<Mass> belowLimit = fat -> fat.le(limit);
```

You ask the question with `rule.test(fat)`. `Predicate` is in `java.util.function`.

</details>

<details>
<summary>The answer</summary>

About 40 mg. But then almost nothing is left in the morning, and one minute of bad luck is the end.

</details>

Now look at real birds. In summer, the hummingbirds in Canada went into torpor when their fat was about **5% of their body mass**. Try that rule. How much fat is left in the morning?

<details>
<summary>The answer</summary>

5% of 3 grams is 150 mg. Your bird goes into torpor after a bit more than 3 hours, and has **106 mg** left in the morning.

In 2025, other scientists wrote about a simple rule, just like yours. They think that the birds want to keep a *reserve* for the morning. In their two kinds of hummingbirds, that was about 116 and 165 mg.

</details>

So why don't they switch off at sunset, and keep even more fat?

<details>
<summary>What scientists think</summary>

Your program can't tell you, because it only counts fat. In torpor, a bird can't fly away from an animal that wants to eat it. It may also be bad for its body. So a bird that has enough fat stays warm, and torpor is for nights when it must.

Before they fly south in autumn, the rule changes. Then they use torpor to *save* fat for the journey, even if they have plenty.

</details>

## How sure is this?

- **Exact:** the calculation, if you make the steps small enough. Try steps of 1 second, and look if your answer changes.
- **From real sources:** the 194 mg, the 5% of the heat in torpor, the limit of 5% of the body mass, and the energy in fat.
- **Our choice:** a bird of exactly 3 grams with 250 mg of fat, a night of 10 hours, 0.5 W at most, and 3.5 J for each gram and degree. Your own choices are just as good. Try what changes!

**Left out:**

- The air is equally cold all night, and there is no wind.
- The heat leaks equally fast in torpor.
- If its body gets close to freezing, a real bird turns its heater up a bit. Yours doesn't, so don't use this program below 5 °C.

You checked your model twice. It said 31 mg per hour, and scientists measured about 34. It said 11.4 °C, and they measured about 13. So your numbers can be about 10% off, but the trick clearly works.

## Extra challenges

**Short naps.** Warming up costs fat. Does the bird save anything if it goes into torpor for only 5 minutes? And for an hour? Count the warming up as well, in air of 10 °C.

<details>
<summary>The answer</summary>

| In torpor | Fat burned | If it had stayed warm |
|---|---|---|
| 5 minutes | 4.8 mg | 5.5 mg |
| 15 minutes | 9 mg | 13 mg |
| 1 hour | 13 mg | 38 mg |
| 2 hours | 15 mg | 69 mg |

In our model, **every nap saves fat**, but a short one saves almost nothing. Most of the fat goes to the warming up, and that costs about the same after one hour as after two.

</details>

**A real night.** Let the air cool down slowly, from 15 °C at sunset to 5 °C at sunrise. Does that change which rule is best?

<details>
<summary>The answer</summary>

No. Going into torpor **at sunset** still saves the most: 196 mg is left. With the 5% rule, it is 101 mg. A bird that stays warm lives for 8.4 hours. On average, this night is just as cold as the one of 10 °C, so all numbers stay close to the old ones.

</details>

**You.** Suppose you weigh 60 kg and cool down to 10 °C. How much fat does it take to warm you up again? And how long, with 1000 W? Why is this a trick for small animals?

<details>
<summary>The answer</summary>

**153 grams** of fat, and **1.6 hours**, even if no heat leaks away. The bird needs less than 8 mg.

You are 20,000 times as heavy as the bird, but 1000 W is only 2,000 times as much as its 0.5 W. So warming up takes you 10 times as long. And a large body cools down slowly as well, so you would save much less in one night.

</details>

Never try to get cold yourself. Humans can't do this: a body temperature below 35 °C is already dangerous.

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The fat in a warm night, the energy in fat, and the 5% limit:** [Reversal of the adipostat control of torpor during migration in hummingbirds](https://doi.org/10.7554/eLife.70062) (2021).
- **The body temperature and the energy in torpor:** [The mitochondrial physiology of torpor in ruby-throated hummingbirds](https://doi.org/10.1242/jeb.248027) (2024).
- **The fat at 10 °C, and the reserve for the morning:** [The hummingbird's adipostat: can a simple rule explain torpor frequency and duration in hummingbirds?](https://doi.org/10.1098/rspb.2024.2489) (2025).
- **How long warming up takes:** [Torpor duration, more than temperature, is key to hummingbird nighttime energy savings](https://www.biorxiv.org/content/10.1101/383679v2.full) (2018).
- **Hummingbirds in the mountains:** [Extreme and variable torpor among high-elevation Andean hummingbird species](https://doi.org/10.1098/rsbl.2020.0428) (2020).
- **The heartbeat in torpor:** [Hummingbird](https://en.wikipedia.org/wiki/Hummingbird) on Wikipedia.
- **Humans who get too cold:** [Hypothermia](https://en.wikipedia.org/wiki/Hypothermia) on Wikipedia.

**Next:** [How fast can evolution go?](the_peppered_moth.md)
