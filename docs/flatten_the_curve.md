# What does flattening the curve change?

**In the spring of 2020, the Netherlands had 1150 beds in intensive care. How many would it have needed for COVID-19, if everybody had just gone on with their lives?**

![A high wave of patients goes far above the line of all beds. A low and long wave stays below it](curve.svg)

- **Level:** 2, from about 15 years old
- **Biology:** how an epidemic grows and stops, and what a hospital can do
- **Java:** a `record`, a loop over the days, a function as a parameter, and a chart
- **You get:** an empty file

It helps if you did [Measles at school](measles_at_school.md) first. There, you followed every student. Here, there are 17.4 million people, so you only count how many there are of each kind.

Guess first: 2000 beds? 10,000? More?

## The biology: three groups

For a new virus, everybody is in one of three groups:

- **Not infected yet.** They can still get it.
- **Contagious.** They have the virus, and can give it to others.
- **Immune.** They had it, and can't get it again for now. In our model, the few who died are here too, because they can't infect anybody either.

People only move from the first group to the second, and from the second to the third. Two scientists from Scotland, Kermack and McKendrick, wrote this down in 1927. It is still the start of almost every calculation about an epidemic.

These are the numbers that scientists in London used in March 2020, when they knew very little about the virus:

| | |
|---|---|
| One person infects, if nobody is immune | 2.4 others |
| Time in which that happens | 6.5 days |
| Infected people who go to a hospital | 4.4% |
| Of those, to intensive care | 30% |
| Days in intensive care | 10 |

## Step 1: one day later

Start with 1000 contagious people, and nobody immune. Calculate the next day from today:

- **newly infected** = contagious × 2.4 × (1 day ÷ 6.5 days) × the part of all people that is not infected yet
- **no longer contagious** = contagious × (1 day ÷ 6.5 days)

How many people are contagious after 3 days? And after a week? Then let it run for 150 days, and draw the three groups with `SimpleChart`.

Work in `src/main/java/jquanta/biology/exercises/level2/FlattenTheCurve.java`.

<details>
<summary>Hint: a good design</summary>

Make a `record` for one day, with a method that gives you the next one:

```java
record Day(double notInfected, double contagious, double immune) {

    Day next() {
        // Who moves to which group?
    }
}
```

A record never changes. So you can't mix up today and tomorrow, and you can keep all days in a `List<Day>`.

</details>

<details>
<summary>Hint: 1 day ÷ 6.5 days</summary>

Use a `Duration` for both. Then you can also write one of them in weeks or hours, and it's still right:

```java
double part = DAY.divide(CONTAGIOUS).si;
```

</details>

<details>
<summary>The answer</summary>

Almost **1800** after 3 days, and about **3900** after a week. So every week, there are 4 times as many.

</details>

<details>
<summary>What the chart should look like</summary>

![The number of contagious people stays low for 30 days, goes up to 4 million on day 51, and comes down again. In the end, more than 15 million people are immune](curve_groups_chart.png)

</details>

For almost a month, you hardly see anything in the chart. Then, on the worst day, **23%** of all people are contagious at the same time.

Why does it stop, before everybody has had it?

<details>
<summary>The answer</summary>

After a while, most of the people that you meet are immune. When one person infects fewer than one other, the group of contagious people gets smaller. **11%** of all people never get the virus.

</details>

## Step 2: the beds

Now count the beds in intensive care. Add a fourth number to your record:

- **arriving** = no longer contagious × 4.4% × 30%
- **leaving** = in intensive care × (1 day ÷ 10 days)

How many people are in intensive care on the worst day? And which day is that?

<details>
<summary>The answer</summary>

About **62,000**, on day 58. That is 54 times as many as there were beds.

Only 1.3% of the infected people need such a bed. But 1.3% of millions of people, in a few weeks, is still far too much.

</details>

## Step 3: flatten it

If people meet fewer others, the virus finds fewer people. Suppose that everybody has 25% fewer contacts, from the first day to the last. Then one person infects 25% fewer others. Do the same for 40% and 50%.

For each of them, find the largest number of people in intensive care, the day on which that happens, and how many people were infected in the end. Draw them in one chart, with a line for the 1150 beds.

<details>
<summary>Is your last number too low?</summary>

A flat curve is also a long one. With 50% fewer contacts, the epidemic takes more than a year. Let your program run for 1500 days.

</details>

<details>
<summary>What the chart should look like</summary>

![Four waves. The more contacts people avoid, the lower, later and longer the wave. Even the lowest one, with 50% fewer contacts, goes above the line of the beds](curve_chart.png)

</details>

<details>
<summary>The answer</summary>

| Fewer contacts | Most in intensive care | Day | Infected in the end |
|---|---|---|---|
| 0% | 62,000 | 58 | 89% |
| 25% | 37,200 | 88 | 74% |
| 40% | 17,700 | 136 | 55% |
| 50% | 5,200 | 240 | 31% |

Look at 25%. The peak is 40% lower, but the number of infected people is only 17% lower. That is what *flattening the curve* does best: the same virus, but not everybody at the same time.

And it isn't enough. Even with half of all contacts, there are 4 to 5 patients for every bed.

</details>

From how many percent do they all fit?

<details>
<summary>The answer</summary>

From **55%** fewer contacts. Then one person infects 2.4 × 0.45 = 1.08 others, so almost exactly one.

The scientists in London found the same with a much larger model. The mildest plans made the peak a lot lower, but still far too high for the hospitals. So there are two different goals. You can *slow down* an epidemic, or you can make it *shrink*: then one person must infect fewer than 1 other.

</details>

## Step 4: a week later

Nobody changes their life on the first day of an epidemic that they can't see yet. So now, let people live normally at first. Then, from one day on, they have 70% fewer contacts.

What is the last day on which they can start, if there must always be a bed for everybody? And what happens if they start one week later? Or two?

<details>
<summary>Hint: contacts that change</summary>

The part of the contacts now depends on the day. You can give a function to your method:

```java
static List<Day> epidemic(int days, IntToDoubleFunction contacts)
```

Then you call it with `epidemic(300, day -> day < start ? 1 : 0.3)`. `IntToDoubleFunction` is in `java.util.function`.

</details>

<details>
<summary>The answer</summary>

| Start on day | Most in intensive care |
|---|---|
| 23 | 1,100 |
| 30 | 4,200 |
| 37 | 13,900 |

Day **23** is the last one. One week later, you need almost 4 times as many beds, for the same measures.

Look also at the *day* of the peak. With a start on day 23, it's on day 34. So for 11 days after everybody has changed their life, it still gets worse in the hospital. Those patients were infected before.

</details>

## Step 5: back to normal

Start on day 23. After 60 days, only 200 people are left in intensive care, and everybody goes back to all of their normal contacts. What happens?

<details>
<summary>The answer</summary>

![A very low wave until day 90, and then a wave up to 59,000 people in intensive care on day 133](curve_wave_chart.png)

It all begins again, and the peak is almost as high as without measures: 59,200 people. Only 2% of all people were immune, so for the virus, almost nothing had changed.

So was it useless? That depends on what you do with the time. In that time, doctors can learn how to treat the illness, hospitals can add beds, and scientists can make a vaccine. A vaccine moves people from the first group to the third, without the illness.

</details>

## What really happened

In March 2020, the Netherlands closed schools, restaurants and sports clubs, and people stayed at home. On 7 April, there were **1424** Dutch COVID-19 patients in intensive care, and some of them were in Germany. That is more than all 1150 beds from before, and there were also other patients. The hospitals had quickly added beds. After that day, the number went down.

Can you say from your program what would have happened without the measures? Not exactly. But without any change, in the measures or in what people do by themselves, it would have been much more than 1424.

Your program can't tell you if a measure is a good idea. Closing a school also harms people, and the program doesn't count that. It only shows what happens to the virus and the beds.

## How sure is this?

- **Measured:** the 1150 beds, the 1424 patients and the 17.4 million people.
- **Estimated in March 2020:** all numbers in the table. The scientists themselves calculated with 2.0 to 2.6 others instead of only 2.4. Later, patients turned out to stay in intensive care longer than 10 days, about 2 to 3 weeks on average in the countries of Europe that were compared.
- **Our choice:** 1000 contagious people at the start. Another number moves the whole curve to an earlier or later day, but hardly changes its height.
- **Left out:** old people get much more ill than young people. People have fixed friends and families, and they change what they do when they see bad news. All of this makes a real peak lower or later than ours. And the 1150 beds were not empty: on average, 70% of them were in use.

So don't trust the 62,000. Trust that it's far more than 1150, and that a week matters.

## Extra challenges

- **Longer in bed.** Let patients stay in intensive care for 20 days. What happens to the peak? Does it double?
- **On and off.** Let people have 70% fewer contacts when more than 500 people are in intensive care, and all their contacts when there are fewer than 100. How many waves do you get in two years?
- **A vaccine.** From day 83, vaccinate 100,000 people a day, while they have 45% of their contacts. When can they safely go back to normal?
- **Flu.** One person with the flu infects about 1.3 others in an ordinary winter. How many people are infected in the end?

## Where the numbers come from

- **The numbers in the table, and the two goals:** [Report 9: Impact of non-pharmaceutical interventions to reduce COVID-19 mortality and healthcare demand](https://www.imperial.ac.uk/mrc-global-infectious-disease-analysis/disease-areas/covid-19/report-9-impact-of-npis-on-covid-19), Imperial College London (16 March 2020).
- **The people, the beds and the measures:** [The Dutch COVID-19 approach: regional differences in a small country](https://pmc.ncbi.nlm.nih.gov/articles/PMC7450952/) (2020).
- **The patients in April 2020, and the 70%:** [First drop in COVID-19 patients treated in ICU since pandemic began](https://nltimes.nl/2020/04/08/first-drop-covid-19-patients-treated-icu-since-pandemic-began), NL Times. There were 1408 on 8 April, 16 fewer than the day before.
- **How long patients stayed:** [a comparison of intensive care in countries of Europe](https://pmc.ncbi.nlm.nih.gov/articles/PMC8632742) (2021).
- **The three groups:** [Kermack–McKendrick theory](https://en.wikipedia.org/wiki/Kermack%E2%80%93McKendrick_theory) on Wikipedia.
- **The flu:** [Estimates of the reproduction number for seasonal, pandemic, and zoonotic influenza](https://pmc.ncbi.nlm.nih.gov/articles/PMC4169819/) (2014).

**Next:** [How does a hummingbird survive the night?](the_hummingbird.md)
