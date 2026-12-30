# How does a giraffe get blood to its head?

**The brain of a giraffe is meters above its heart. How hard must that heart pump, and could your own heart do it?**

![A giraffe. Its brain is 1.5 to 3 meters above its heart](giraffe.svg)

- **Level:** 2, from about 15 years old
- **Biology:** blood pressure, and how animals fit their shape
- **Java:** small methods, turning a formula around, and a chart
- **You get:** an empty file

Do [Why do you have a heart?](why_do_you_have_a_heart.md) first. Then you know why no big animal can live without one.

## The biology: blood pressure

Your heart pushes blood through your body. How hard it pushes is your *blood pressure*. Doctors measure it in *millimeters of mercury*, or mmHg. That sounds strange, but it's just how high the pressure can push up mercury in a tube.

A healthy adult has about 120 over 80: 120 when the heart squeezes, and 80 when it rests. The average over a whole heartbeat is about 93, because the rest takes longer.

But blood is heavy. To get it up to your head, your heart has to lift it. The higher the head, the more pressure is lost on the way:

**pressure lost = density of blood × gravity × height**

Blood has a density of 1060 kg/m³, and gravity on Earth is 9.81 m/s².

**Guess first:** your own heart gives an average of 93 mmHg. How high could it lift your blood, until no pressure is left: **30 centimeters**, **1.2 meters** or **5 meters**?

## Step 1: your own head

Your brain is about 30 centimeters above your heart. Your heart gives 93 mmHg. How much is left at your brain?

Work in `src/main/java/jquanta/biology/exercises/level2/GiraffeHeart.java`. Make a method that calculates the pressure of a column of blood. You will need it in every step.

<details>
<summary>Hint: Java says "SIQuantity cannot be converted to Pressure"</summary>

DJUnits knows many combinations, but not a density times an acceleration. You can tell it what the answer should be. It then checks the unit for you when the program runs:

```java
density.multiply(gravity).multiply(height).as(Pressure.Unit.Pa)
```

</details>

<details>
<summary>The answer</summary>

About 70 mmHg. You lose 23 on the way up.

When you lie down, your head is as high as your heart, and you lose nothing. If you then stand up very fast, the pressure in your brain drops for a moment. That is why you can get dizzy.

</details>

## Step 2: the heart of a giraffe

The brain of a giraffe gets about 100 mmHg. In adult giraffes, it is between 1.5 and 3 meters above the heart.

1. How much pressure must the heart give if the brain is 1.5 meters higher?
2. And for a very tall giraffe, with 3 meters?

<details>
<summary>The answer</summary>

1. 217 mmHg: 117 to lift the blood, and 100 for the brain.
2. 334 mmHg.

Scientists have measured the blood pressure of real giraffes. At the heart, it was about **200 mmHg**, twice as much as yours. So your program is close!

For a human, 200 would be dangerous. For a giraffe it's healthy. Its heart weighs about 11 kilograms, and its wall can be more than 7 centimeters thick.

</details>

## Step 3: a giraffe with your heart

Suppose a giraffe had *your* heart, which gives 93 mmHg. How high could it lift the blood, until no pressure is left at all?

<details>
<summary>Hint</summary>

You know how much pressure you lose in 1 meter. How many times does that fit into 93 mmHg?

</details>

<details>
<summary>The answer</summary>

Only **1.2 meters**. The blood would not even reach its brain, and the giraffe would faint right away.

So a long neck alone is not enough. The heart, the blood vessels and the neck had to change **together**, in small steps, over millions of years.

</details>

## Step 4: a drink of water

Now the giraffe bends down to drink. Its head is suddenly 1.5 meters *below* its heart. Suppose that the heart keeps giving 217 mmHg. How much pressure does the head get?

<details>
<summary>The answer</summary>

334 mmHg, more than three times as much as its brain is used to. This time, the blood adds pressure instead of taking it away.

</details>

That could damage the brain. How do you think a giraffe survives it?

<details>
<summary>The answer</summary>

With several tricks at once:

- The blood pressure at the heart goes down when the giraffe lowers its head.
- The small blood vessels of the brain squeeze themselves narrower when the pressure gets too high, so less blood gets in.
- The big veins in its neck have valves, so blood can't flow back down into the head.

</details>

## Step 5: the longest necks ever

Draw how much pressure a heart must give if the brain is 0 to 10 meters above it, and gets 100 mmHg. Use `SimpleChart`.

Then look at the dinosaurs. Some *sauropods* had necks of many meters. Scientists calculated that the heart of such a dinosaur had to give about 700 mmHg if it held its neck straight up. How high was its brain above its heart?

<details>
<summary>What the chart should look like</summary>

![A straight line from 100 mmHg at 0 meters to 880 mmHg at 10 meters](giraffe_chart.png)

</details>

<details>
<summary>The answer</summary>

About 7.7 meters. You can read it from your chart, or use your method from step 3. Don't forget that 100 of the 700 mmHg is for the brain.

</details>

Do you believe that an animal could do this?

<details>
<summary>What scientists think</summary>

They don't agree! Some say that no heart could do this, so these dinosaurs kept their necks low, and grazed like a big vacuum cleaner. Others look at the bones, and think that some of them did hold their heads high.

Nobody can measure the blood pressure of a dinosaur. But with a short program, you can show what the problem is.

</details>

## How sure is this?

- **Exact:** how much pressure you lose for every meter. That is only the weight of the blood.
- **From real sources:** the blood pressure of people and giraffes, the density of blood, and the 700 mmHg of the dinosaur. But nobody ever measured a dinosaur. That number was calculated as well.
- **Our choice:** 30 centimeters for your own head. We also used 1.5 meters for the drinking giraffe. Every giraffe is different.

**Left out:**

- The heart also needs pressure to push the blood through narrow vessels.
- Some scientists think that the blood that goes down in the neck helps to pull up the blood on the other side, like water in a siphon. Others measured that it doesn't.

Your program says 217, and scientists measured about 200. For a calculation with one formula, that is very close.

## Extra challenges

**Your feet.** Your feet are about 1.2 meters below your heart. What is the pressure there when you stand? And when you lie down? Why do your feet feel better on a chair after a long day?

<details>
<summary>The answer</summary>

When you stand, it is **187 mmHg**: 93 from your heart, and 94 from the blood above your feet. When you lie down, it is only the 93. With your feet on a chair, most of that extra pressure is gone as well.

</details>

**On the Moon,** gravity is only 1.62 m/s². How high could your heart lift blood there? Could a giraffe with your heart live there?

<details>
<summary>The answer</summary>

**7.2 meters**, 6 times as high as on Earth. A giraffe with a neck of 1.5 meters would have 74 mmHg left in its brain, and a very tall one 54. That is less than the 100 it is used to, but the blood gets there. Your own brain gets 70 on Earth. Now it only needs air to breathe.

</details>

**How tall can an animal be?** Suppose that no heart can give more than 400 mmHg, and that the brain needs 100. What is the greatest height of a brain above a heart?

<details>
<summary>The answer</summary>

**3.8 meters**. A very tall giraffe, with 3 meters, is already close to that.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The blood pressure of giraffes:** [The Remarkable Cardiovascular System of Giraffes](https://doi.org/10.1146/annurev-physiol-031620-094629) (2021), and [Hemodynamics and Drinking in the Giraffe](https://pmc.ncbi.nlm.nih.gov/articles/PMC12012874/) (2025).
- **The siphon:** [A Preliminary Study on the Siphon Mechanism in Giraffe](https://pmc.ncbi.nlm.nih.gov/articles/PMC9740075/) (2022).
- **The heart and the valves:** [Giraffe](https://en.wikipedia.org/wiki/Giraffe) on Wikipedia.
- **The density of blood:** [Blood](https://en.wikipedia.org/wiki/Blood) on Wikipedia.
- **The dinosaurs:** [Hearts, neck posture and metabolic intensity of sauropod dinosaurs](https://doi.org/10.1098/rspb.2000.1225) (2000), and [Sauropod neck posture](https://en.wikipedia.org/wiki/Sauropod_neck_posture) on Wikipedia.

**Next:** [What does your DNA say?](read_the_dna.md)
