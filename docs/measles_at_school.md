# How does measles go through a school?

**Somebody had measles, one of the most contagious diseases, in a school with 663 students. Only 8 of them got sick. Was that luck?**

![Two schools with one sick student. In one, nobody is immune. In the other, 95 of 100 are](measles.svg)

- **Level:** 2, from about 15 years old
- **Biology:** how a virus spreads, and how vaccination protects a group
- **Java:** an `enum`, an array, chance, and repeating a simulation
- **You get:** an empty file

Guess first: how many of the 663 students would have been sick if nobody had been vaccinated?

## The biology: 15 others

Measles is a disease that you get from a virus. It travels through the air, when somebody breathes, coughs or sneezes. You get a high fever and a rash, and some people get very ill.

If nobody is protected, one sick person infects about 12 to 18 others. We use 15. After that, people are *immune*: they can't get it again. You can also become immune without being sick, with a vaccination.

## Step 1: a school without vaccinations

For the virus, a student is always one of these three:

```java
enum State { NOT_IMMUNE, SICK, IMMUNE }
```

Make a school of 663 students. One of them is sick. Then play in rounds of about two weeks:

- Everybody who is sick meets 15 students, by chance.
- If such a student is not immune, they are sick in the next round.
- Who was sick, is immune in the next round.

Stop when nobody is sick anymore. How many are sick in each round? Draw it with `SimpleChart`.

Work in `src/main/java/jquanta/biology/exercises/level2/MeaslesAtSchool.java`.

<details>
<summary>Hint: how do you store a school?</summary>

An array with one `State` for every student is enough: `State[] school = new State[663];`. With `Arrays.fill`, you give all of them the same state.

</details>

<details>
<summary>Is everybody sick after one round?</summary>

You probably change the school while you are still playing the round. Then somebody who has just been infected meets 15 others at once. Make a copy with `school.clone()`, read from the old one, and write in the new one.

</details>

<details>
<summary>The answer</summary>

Your numbers are a bit different every time. One of our outbreaks:

| Round | 1 | 2 | 3 | 4 | 5 |
|---|---|---|---|---|---|
| Sick | 1 | 14 | 169 | 468 | 11 |

In only 10 weeks, **all 663** students had measles.

</details>

<details>
<summary>What the chart should look like</summary>

![The number of sick students goes up to more than 450 after 6 weeks, and then down to almost 0](measles_chart.png)

</details>

Why does it stop, even though nobody does anything against it?

## Step 2: the real school

This really happened, at a boarding school in the United States. In 2003, a student had caught measles abroad. 629 of the 663 students had been vaccinated twice. Give them the state `IMMUNE`, and run your program ten times.

<details>
<summary>The answer</summary>

Ours gave 1, 1, 1, 1, 2, 4, 7, 7, 8 and 14 sick students, the first one included.

Chance is now very important. Sometimes the virus doesn't find anybody, and sometimes it keeps going for months.

</details>

With so much luck, one run tells you nothing. Let your program play the outbreak 100,000 times. How many students are sick on average? And how often are there 8 or more, like in the real school?

<details>
<summary>The answer</summary>

On average 3. In almost half of the outbreaks, nobody else gets sick. In about **9%**, there are 8 or more.

So what happened in the real school was a bit of bad luck, but not strange at all. And without vaccinations, it would have been a disaster.

</details>

## Step 3: you can't be vaccinated

Some people can't be vaccinated, for example because they are too young, or because of an illness. Suppose that you are one of them. Does it help you if the *others* are vaccinated?

Change the share of immune students from 0% to 98%. Repeat every outbreak 1000 times. Which share of the students who are *not* immune gets sick? Draw a chart.

<details>
<summary>What the chart should look like</summary>

![The line stays at 100% until about 70% of the students are immune, and then falls fast, to almost 0% at 98%](measles_immune_chart.png)

</details>

<details>
<summary>The answer</summary>

| Immune | Sick, of those who are not immune |
|---|---|
| 0 to 60% | 100% |
| 70% | 99% |
| 80% | 91% |
| 90% | 34% |
| 94% | 8% |
| 98% | 3% |

If half of the school is vaccinated, that doesn't help you at all. But if almost everybody is, the virus can't reach you, although you have no protection yourself. This is called *herd immunity*.

</details>

## Step 4: find the limit

Where is the border between a large and a small outbreak? You can calculate it, without a simulation. When does one sick student infect fewer than one other?

<details>
<summary>Hint</summary>

A sick student meets 15 others. Suppose that 20% of them are not immune. How many does that student infect?

</details>

<details>
<summary>The answer</summary>

If fewer than 1 of the 15 is not immune. That is less than 6.7%, so **more than 93%** must be immune.

For measles, doctors say that at least 95% should be vaccinated. Now you know where such a number comes from.

</details>

What is the limit for a virus with which you infect only 3 others?

<details>
<summary>The answer</summary>

More than 67%. The easier a virus spreads, the more people must be immune.

</details>

## Step 5: why 95%, and why less for the flu?

Make a method that gives you the limit for every virus: `limit(double infects)`. Try it for these four:

| Virus | One person infects |
|---|---|
| Flu, in an ordinary winter | 1.28 |
| Flu of 1918 | 1.80 |
| COVID-19, at the start of 2020 | 2.4 |
| Measles | 15 |

<details>
<summary>The answer</summary>

**limit = 1 − 1 ÷ infects**

| Virus | Must be immune |
|---|---|
| Flu, in an ordinary winter | 22% |
| Flu of 1918 | 44% |
| COVID-19, at the start of 2020 | 58% |
| Measles | 93% |

For the flu in winter, that is 22% *extra*. Many people are already partly immune, because they had the flu before. That is one reason why the 1.28 is so low.

</details>

But *immune* is not the same as *vaccinated*. No vaccine protects everybody. One dose of the measles vaccine protects 93 of 100 people, and two doses protect 97 of 100.

How many percent of all people must be vaccinated against measles, with two doses? Is one dose enough, if everybody gets it? And what if one person infects 12 others, or 18, instead of 15?

<details>
<summary>The answer</summary>

Divide the limit by the part that is protected:

| One person infects | Must have two doses |
|---|---|
| 12 | 94.5% |
| 15 | 96.2% |
| 18 | 97.4% |

So that is why doctors say **at least 95%**. It is not a round number that somebody liked.

With one dose and 15 contacts, you need 100.4% of all people. That is impossible! Measles spreads so easily that one dose is not enough, even if everybody gets it.

</details>

In 2025, 84% of all children in the world had one dose, and 77% of all children had also had the second one. How many others does one sick child infect, if all the others are children like that?

<details>
<summary>The answer</summary>

77% × 0.97 + 7% × 0.93 = **81%** of the children are immune. Of the 15 others, 19% are not, so that is **2.8** children. That is more than 1, so measles can keep spreading.

This is an average of the whole world. In some countries, almost everybody is vaccinated, and in others, far fewer are. An outbreak needs only one place where too few people are immune.

</details>

## Step 6: does the vaccine work?

Of the 8 sick students, 6 had been vaccinated twice, and only 2 had never been vaccinated. Somebody says: "You see? Vaccinated students get measles more often!" What is wrong with that?

<details>
<summary>The answer</summary>

There were far more vaccinated students:

- vaccinated twice: 6 of 629, about **1%**
- never vaccinated: 2 of 8, or **25%**

And that 25% is too low, because most of the 8 were quickly vaccinated when the outbreak started. Scientists calculated that two vaccinations protected about 99% of the students.

Always ask: how many of *how many*?

</details>

## How sure is this?

- **Measured:** the numbers of the real school.
- **Our choice:** 15 contacts for everybody, and rounds of two weeks. Scientists found very different numbers of contacts in different places.
- **Left out:** your friends are not chosen by chance, sick students stay at home, and the school did something against the outbreak. Also, 26 students had been vaccinated once. Your program treats them as not immune, and in real life, most of them probably were.

## Extra challenges

- **Stay at home.** Let sick students stay at home after they have met 5 others. How many must be immune now?
- **One class.** Put all students who are not immune in the same class, and let students meet mostly their own class. Is 95% in the whole school still enough?
- **Your own virus.** Give it another number of contacts, and find the limit, first with a calculation and then with your program.

## Where the numbers come from

- **The school:** [A limited measles outbreak in a highly vaccinated US boarding school](https://pubmed.ncbi.nlm.nih.gov/16322148/) (2005).
- **The number of contacts:** [The basic reproduction number of measles](https://pubmed.ncbi.nlm.nih.gov/28757186/) (2017).
- **The disease:** [Measles](https://www.who.int/news-room/fact-sheets/detail/measles), World Health Organization.
- **The flu:** [Estimates of the reproduction number for seasonal, pandemic, and zoonotic influenza](https://pmc.ncbi.nlm.nih.gov/articles/PMC4169819/) (2014). **COVID-19:** [Report 9](https://www.imperial.ac.uk/mrc-global-infectious-disease-analysis/disease-areas/covid-19/report-9-impact-of-npis-on-covid-19), Imperial College London (2020).
- **93 and 97 of 100:** [Measles vaccination](https://www.cdc.gov/measles/vaccines/), CDC.
- **The children in 2025:** [Measles](https://www.who.int/news-room/fact-sheets/detail/measles), World Health Organization.
- **The 95%:** [Measles](https://en.wikipedia.org/wiki/Measles) on Wikipedia.

**Next:** [What does your DNA say?](read_the_dna.md)
