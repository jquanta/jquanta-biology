# How do bacteria beat an antibiotic?

**In 1947, doctors gave a new drug to patients with tuberculosis. At first, many of them got better. But in 35 of 41 patients, the bacteria became resistant: the drug stopped working. What had happened inside them?**

![Before the drug, one of 36 bacteria is resistant. When you feel better, only a few are left. Later, there are many again, and all of them are resistant](resistance.svg)

- **Level:** 3, from about 17 years old
- **Biology:** mutations, natural selection and resistance to antibiotics
- **Java:** a `record`, an `enum` with a value, and a simulation with very rare events
- **You get:** an empty file. You design the program yourself

It helps if you did [A billion bacteria](a_billion_bacteria.md) and [The peppered moth](the_peppered_moth.md) first.

Guess first: today, a patient with tuberculosis gets four drugs at the same time. Why not one good one?

## The biology: a rare mistake

Tuberculosis, or TB, is an illness of the lungs, and a bacterium causes it. In 2025, more than a million people died from it. It can be cured with *antibiotics*: drugs that kill bacteria, or stop them from growing.

When a bacterium divides, it copies its DNA, and sometimes it makes a mistake: a *mutation*. Almost always, that does nothing useful. But very rarely, it changes exactly the part of the bacterium that a drug attacks. Then the drug doesn't work on that bacterium anymore, or on its children. It is *resistant*.

For TB, scientists measured how often that happens at one division:

| Drug | Chance of resistance |
|---|---|
| Streptomycin, the drug of 1947 | 2.95 × 10⁻⁸ |
| Isoniazid | 2.56 × 10⁻⁸ |
| Rifampicin | 2.25 × 10⁻¹⁰ |

So for streptomycin, that is once in 34 million divisions. That sounds like never.

## Step 1: before the drug

There can be a hundred million bacteria in one hole in a sick lung. Suppose that they all come from one bacterium that is not resistant. After 27 divisions, there are 2²⁷, so 134 million.

Let them grow in your program. How many of them are resistant to streptomycin, *before* the patient gets any drug? Do it for ten patients.

Work in `src/main/java/jquanta/biology/exercises/level3/ResistantBacteria.java`.

<details>
<summary>Hint: don't make 134 million objects</summary>

You only need two numbers for each patient: how many bacteria are *sensitive*, so that the drug works on them, and how many are resistant. At every division, both numbers double, and a few children of sensitive bacteria become resistant.

</details>

<details>
<summary>Hint: how many mutations?</summary>

If 67 million bacteria divide, and the chance is 2.95 × 10⁻⁸, then you expect 2 mutations on average. But sometimes there are 0, and sometimes 5. For something rare with many chances, this method of Donald Knuth gives you such a number:

```java
static long poisson(double average, Random random) {
    double limit = Math.exp(-average);
    double product = random.nextDouble();
    long times = 0;
    while (product > limit) {
        product *= random.nextDouble();
        times++;
    }
    return times;
}
```

</details>

<details>
<summary>The answer</summary>

Your numbers are different every time. Ours were 7, 11, 14, 4, 12, 7, 5, 6, 12 and 6.

Run it more often, and sometimes you get hundreds. Then the mutation came early, and that bacterium had many children.

</details>

So the resistant bacteria are there already, before the drug. They didn't learn anything from it. In 1943, Salvador Luria and Max Delbrück proved this for bacteria and a virus that attacks them, with the same jumping numbers that you see here. They shared a Nobel Prize in 1969.

## Step 2: one drug

Take a patient with 10 resistant bacteria among the 134 million. Now give the drug. We choose:

- Every day, half of the sensitive bacteria die.
- The resistant ones don't notice anything, and divide once a day. TB bacteria are slow: *E. coli* can do that in 20 minutes.

Draw the sensitive bacteria, the resistant ones, and all of them together. Use `Math.log10`, because the numbers are so different. On which day are there the fewest? And when are there as many as before?

<details>
<summary>What the chart should look like</summary>

![A V. The line of all bacteria goes down for 12 days, and then up again. After 24 days, it's as high as at the start](resistance_chart.png)

8 on the axis means 10⁸, so a hundred million. 5 is a hundred thousand.

</details>

<details>
<summary>The answer</summary>

The fewest on day **12**: about 74,000. That is less than 0.1% of what there was, so the patient feels much better.

On day **24**, there are as many as before. But now almost all of them are resistant. The same drug does nothing anymore.

</details>

No bacterium has changed during these days. The drug killed the others, and so it *selected* the resistant ones. It is the same as with the birds and the moths, but much faster.

## Step 3: 41 patients

In that trial of 1947, 35 of the 41 patients that could be checked had resistant bacteria after a while. That is 85%.

What does your program say? Make many patients as in step 1, and count in how many of them there is at least one bacterium that is resistant to streptomycin. Then try the other two drugs.

<details>
<summary>The answer</summary>

| Drug | Patients with a resistant bacterium |
|---|---|
| Streptomycin | 98% |
| Isoniazid | 97% |
| Rifampicin | 3% |

</details>

The program says 98%, and the real trial says 85%. Change one thing: let the bacteria divide 26 times instead of 27, so there are half as many.

<details>
<summary>The answer</summary>

Now it's **86%** for streptomycin.

That doesn't prove that there were 67 million bacteria in every patient. Real patients are all different, and we don't know their numbers. But it shows that a mutation of one in 34 million is enough to explain what the doctors saw.

And it shows something else. The more bacteria there are, the more likely it is that one of them is resistant. So it's better to treat an illness like this early.

</details>

## Step 4: two drugs

Rifampicin looks good, but with millions of patients, 3% is still a lot. So use two drugs, and take streptomycin and isoniazid. Alone, both of them fail almost always.

1. First one drug, and the other one when the first has failed. In how many percent of the patients do both fail?
2. Both at the same time. Now a bacterium only survives if it's resistant to *both*, before you start. How likely is that?

<details>
<summary>Hint for question 1</summary>

After the first drug has failed, the lung is full again, and all bacteria are resistant to that drug. They grew from a few. So for the second drug, you are back at step 1.

</details>

<details>
<summary>Hint for question 2: a quick estimate</summary>

A bacterium needs two rare mistakes. If both have to happen at the same division, you multiply the chances. And there are 134 million chances for it.

</details>

<details>
<summary>The answer of the quick estimate</summary>

2.95 × 10⁻⁸ × 2.56 × 10⁻⁸ × 134 million = 1 in **9.9 million** patients.

</details>

That estimate is much too good. What did it forget?

<details>
<summary>Hint</summary>

The two mistakes don't have to happen at the same division. First one, and some divisions later, the other one in one of the children.

So follow the *average* number of bacteria that are resistant to only the first drug, and to only the second one. At every division, each of them has a small chance to get the other mutation too. Add up all those chances.

</details>

<details>
<summary>The answer</summary>

- **One after the other:** both fail in **95%** of the patients.
- **At the same time:** in 1 of about **395,000** patients.

They are the same two drugs! The only difference is that the bacteria don't get the time to solve the two problems one by one.

</details>

The doctors found this out too. They gave streptomycin together with a second drug, called PAS. After that, resistance appeared in at most 9% of the patients, instead of in most of them. Your program says that it should be much rarer still. What could be different in a real patient?

<details>
<summary>What could be different</summary>

Both drugs must reach every bacterium, all the time. If a patient forgets one of them, or if one hardly gets into a part of the lung, then the bacteria there meet only one drug. And then you are back at step 2.

Also, a patient can be infected by somebody whose bacteria were resistant already.

</details>

## Step 5: feeling better

A patient without any resistant bacteria feels fine after 14 days, and stops. How many bacteria are left in your program? How many days does it take until there is less than one?

<details>
<summary>The answer</summary>

**8192** are left after 14 days. If they divide once a day, the lung is full again after 14 more days.

It takes **28 days** until there is less than one.

In real life, it takes much longer: patients take their drugs for 4 to 6 months. Some TB bacteria hardly divide, and then most drugs hardly hurt them. Your program doesn't know about those.

</details>

So must you always take all your pills? For TB, yes. The World Health Organization says that it's dangerous to stop early without medical advice, and that the bacteria can become resistant.

But for many ordinary infections, it's different. There, your own body does a large part of the work, and scientists have found that a shorter treatment often works just as well. The antibiotic also reaches the harmless bacteria in your gut and on your skin. It selects the resistant ones there too, every day that you take it. So more is not always better.

<details>
<summary>What does that mean for you?</summary>

- Ask your doctor how long you should take an antibiotic, and don't decide it yourself.
- Never use what is left over, or what was meant for somebody else.
- Antibiotics do nothing against a virus, such as a cold or the flu. Then you only select resistant bacteria, and get nothing for it.

</details>

## How sure is this?

- **Measured:** the chances of a mutation, in a laboratory. And the 35 of 41 patients.
- **Our choice:** 27 divisions from one bacterium, half of the bacteria that die in a day, and one division a day. Real TB bacteria divide every 18 to 24 hours if everything is perfect. In a patient, many die, and many wait.
- **Too fast:** in your program, the resistant bacteria take over in about 12 days. In the trial, it took about 45 days for half of the patients. That fits with bacteria that grow more slowly in a lung than in our program.
- **Left out:** the defense of your own body. And a mutation often has a price: many resistant bacteria grow a bit more slowly when there is no drug.

For the whole world, scientists estimate that 1.27 million people died in 2019 because bacteria were resistant. TB is only one of the illnesses in that number.

## Extra challenges

- **Three drugs.** Calculate the chance for streptomycin, isoniazid and rifampicin together. How many patients would you need, before you expect one in whom all three fail?
- **A forgotten week.** Give both drugs, but let the patient forget one of them in the second week. Follow four groups of bacteria: sensitive, resistant to one, to the other, and to both. What happens?
- **The price of resistance.** Let resistant bacteria divide only 0.9 times a day when there is no drug. A patient has as many resistant as sensitive bacteria, and stops with the drug. After how many days is only 1% resistant?
- **Stairs or a cliff.** In 2016, scientists let *E. coli* grow on a plate of 120 by 60 centimeters. On each part, there was more antibiotic than on the one before, up to 3000 times what normally stops them. The bacteria reached the end in 10 days. But they could not go directly from no antibiotic to the highest dose. Simulate it: every step needs one more mutation. Why are stairs so much easier than a cliff?

## Where the numbers come from

- **The trial of 1947, and the 35 of 41 patients:** [Streptomycin treatment of pulmonary tuberculosis](https://tbrieder.org/publications/classics/rm03047.pdf), Medical Research Council (1948).
- **Two drugs, and how many bacteria there are:** [Origins of combination therapy for tuberculosis](https://journals.asm.org/doi/pdf/10.1128/mbio.01586-16) (2017).
- **The chances of a mutation:** measured by Hugo David in 1970, in the table of [this review of the treatment of tuberculosis](https://www.dovepress.com/article/download/7922).
- **TB today, and 4 to 6 months:** [Tuberculosis](https://www.who.int/news-room/fact-sheets/detail/tuberculosis), World Health Organization.
- **How fast they divide:** [Mycobacterium tuberculosis](https://en.wikipedia.org/wiki/M_tuberculosis) on Wikipedia.
- **Resistant before the drug:** [Luria–Delbrück experiment](https://en.wikipedia.org/wiki/Luria%E2%80%93Delbr%C3%BCck_experiment) on Wikipedia.
- **Is shorter also good?** [Has the antibiotic course had its day?](https://www.phc.ox.ac.uk/news/has-the-antibiotic-course-had-its-day) (2017). Not all doctors agree with everything in it.
- **The 1.27 million:** [Global burden of bacterial antimicrobial resistance in 2019](https://pmc.ncbi.nlm.nih.gov/articles/PMC8841637) (2022).
- **The large plate:** [Spatiotemporal microbial evolution on antibiotic landscapes](https://pmc.ncbi.nlm.nih.gov/articles/PMC5534434) (2016).
