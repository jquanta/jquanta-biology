# How many wolves can the Veluwe feed?

**In 2018, a wolf settled on the Veluwe, a big area of forest and heath in the middle of the Netherlands. Now several packs live there, on deer and wild boar. How many wolves can the Veluwe feed?**

![The Veluwe: 1,100 square kilometers with red deer, wild boar, roe deer and a pack of wolves](wolves.svg)

- **Level:** 2, from about 15 years old
- **Biology:** predators and prey, how a herd grows, and territories
- **Java:** small methods, a loop over the years, a chart, and your own unit in DJUnits
- **You get:** an empty file

## The biology: predators and prey

Wolves are *predators*: they hunt other animals, their *prey*. A wolf lives in a *pack*, which is a family: two parents and their young. A pack has 5 wolves on average, but it can be anything from 2 to 9. The young leave when they are 1 or 2 years old, and look for a place of their own.

That place is a *territory*. A pack defends its territory against other wolves. In Europe, a territory is usually about 200 km², but it can be anything from 80 to 400 km².

On the Veluwe, wolves mostly eat wild boar, red deer and roe deer. Scientists looked at what is in wolf droppings there: 60% wild boar, 18% red deer and 16% roe deer.

Every spring, people count the deer and the boar. After that, the young are born. Each year, a herd grows by about:

- **red deer:** 30 to 35% of the spring count. We use 30%.
- **wild boar:** 130% after a poor year. After a year with lots of food, such as acorns, it can be 200% or more. Wild boar have many piglets!
- **roe deer:** a doe raises 0.7 young a year. We say that half of the roe deer are does, so the herd grows by 35%.

Wolves can eat the new animals. If they eat more than that, the herd gets smaller every year.

**Guess first:** how many packs of wolves can the deer and the wild boar of the Veluwe feed: about **5**, **20** or **50**? And do you think that there are really that many?

## Step 1: how much prey is there?

The Veluwe is about 1,100 km². In the spring of 2025, people counted 1,822 red deer and 2,412 wild boar there. Roe deer are hard to count, so they are estimated differently: there are about 2.24 roe deer per 100 hectares.

1. How many red deer and how many wild boar live on one square kilometer?
2. How many roe deer live on the whole Veluwe?
3. How many prey animals live on one square kilometer, all together? And how many is that on the whole Veluwe?

Work in `src/main/java/jquanta/biology/exercises/level2/VeluweWolves.java`.

<details>
<summary>Hint: animals per square kilometer</summary>

DJUnits has a quantity for "things per area": `ArealObjectDensity`. Its only unit is "per square meter", and that is a very small number for deer. So make your own unit, "per square kilometer". A square kilometer is a million square meters, so one per km² is 0.000001 per m²:

```java
static final ArealObjectDensity.Unit PER_KM2 =
        (ArealObjectDensity.Unit) ArealObjectDensity.Unit.per_m2
                .deriveUnit("/km2", "per square kilometer",
                        1e-6, UnitSystem.SI_DERIVED);
```

You need `import org.djunits.unit.system.UnitSystem;`. Now `new ArealObjectDensity(2.24, PER_KM2)` works, and so does `density.format(PER_KM2)`.

Some more tricks:

- `area.reciprocal()` is 1 divided by the area. That is an `ArealObjectDensity`: one animal on the whole area. Use `scaleBy(..)` to make it 1,822 animals.
- `density.multiply(area)` gives a `Dimensionless`: just a number of animals. Its `.si` is that number.
- 100 hectares is exactly 1 km².

</details>

<details>
<summary>The answer</summary>

1. 1.66 red deer and 2.19 wild boar per km².
2. 2,464 roe deer.
3. 6.09 prey animals per km², so 6,698 on the whole Veluwe.

Turn it around with `reciprocal()`, and you get an `Area`: there is one prey animal for every 16 hectares.

</details>

## Step 2: what does a pack eat?

In the Białowieża forest in Poland, scientists studied what wolves eat and kill. A wolf there eats 5.58 kg of meat a day, and kills 0.116 animals a day. We use those numbers for the Veluwe.

**Careful: a wolf does not always kill only what it eats.** These numbers are averages for wolves that hunt wild deer and boar in a big forest. Sometimes a wolf kills many animals at once, many more than it can eat. This is called *surplus killing*. It happens mostly with sheep, also on the Veluwe:

- In July 2024, 41 sheep were bitten dead in one night on the heath of Noord-Ginkel, near Ede, probably by wolves. 15 more were hurt.
- In the summer of 2025, one wolf jumped almost 20 times over a wolf fence in Barneveld, and killed about 60 sheep in a few months.

Does a wolf kill for fun? Scientists think not. A wolf has to work hard for every meal, because wild deer run away, and a hunt often fails. So a wolf kills whenever it gets the chance. Sheep in a field can't get away, and often don't even try. With wild prey, surplus killing is rare. The wolf scientist David Mech saw it only twice in 30 years of studying wolves and deer, both times when the snow was unusually deep.

In more than 700 droppings of wolves on the Veluwe and in Drenthe, scientists found few sheep, even though many sheep are attacked. One possible reason: the wolves kill more sheep than they eat. Another one: some attacks may be by young wolves that have left their pack and live alone. Their droppings are hard to find. So our model only counts the wild animals that packs eat. Sheep that are killed and left behind are not in it.

1. How much meat does one wolf eat in a year? And a pack of 5?
2. How many animals does a pack kill in a year?
3. How much meat does a wolf get from one animal?

<details>
<summary>Hint: kilograms per day</summary>

DJUnits has no year, so use `new Duration(365, Duration.Unit.day)`.

A `Mass` divided by a `Duration` is a `FlowMass`: kilograms per day. A `Dimensionless` divided by a `Duration` is a `Frequency`: animals per day. Multiply them by a year, and you get a `Mass` and a number back.

</details>

<details>
<summary>The answer</summary>

1. 2,037 kg for one wolf. A pack eats 10,200 kg, which is 10.2 metric tons.
2. 212 animals a year.
3. 48 kg. In DJUnits, a `FlowMass` divided by a `Frequency` is a `Mass`.

48 kg is not a lot for a red deer. But wolves often catch young animals. On the Kroondomein Het Loo, a big estate on the Veluwe, the wolves mainly eat calves and piglets.

</details>

## Step 3: how many packs can the food feed?

The wolves may eat the new animals of each year, but not more.

1. How many new red deer, wild boar and roe deer are born in a year? How many is that together, and per km²?
2. How many packs of 5 can live on that? How many wolves is that?

<details>
<summary>The answer</summary>

1. 547 red deer, 3,136 wild boar and 862 roe deer. Together 4,545 new animals a year, or 4.13 per km².
2. 4,545 ÷ 212 = **21.5 packs**, or 107 wolves. So about **20** was the best guess.

Most of the food is wild boar, because they have the most young. That fits the droppings: 60% wild boar.

</details>

## Step 4: year after year

What happens if there are too many wolves? Put all prey animals together in one group. In step 3, it grew by 4,545 of 6,698 animals in one year, so by 67.9%.

Make a loop over the years. Every year:

**prey next year = prey + new animals − what the packs kill**

Prey can't go below zero. Draw the prey for 8 years with `SimpleChart`, for 21, 22 and 25 packs.

<details>
<summary>Hint: one point at a time</summary>

Keep the prey in a plain `double`, because it's a number of animals. Add one point per year with `chart.addPoint("21 packs", year, prey)`.

</details>

<details>
<summary>What the chart should look like</summary>

![With 21 packs, the prey grows to 15,736 after 8 years. With 22 packs, it is gone after 8 years. With 25 packs, after 4 years](wolves_chart.png)

</details>

<details>
<summary>The answer</summary>

- **21 packs:** the wolves eat a little less than the new animals. The prey grows, slowly at first and then faster and faster.
- **22 packs:** in the first year, only 113 animals too many are eaten. But next year there are fewer animals, so fewer young, and the wolves eat just as much. After 8 years, the prey is gone.
- **25 packs:** the prey is gone after 4 years.

So there is a balance at 21.5 packs, but it is like a pencil standing on its tip. Just a little more or less, and it falls over.

Real wolves don't keep eating 212 animals a year when the prey is almost gone. They catch less, some of them starve, and young wolves leave. Your program leaves that out.

</details>

## Step 5: how many territories fit?

The food is not the only limit. A pack needs its own territory, usually about 200 km².

1. How many territories of 200 km² fit on the Veluwe?
2. And if they are 400 km²? Or only 80 km²?
3. In 2024, there were 7 packs on the Veluwe. How much space does each pack have?

<details>
<summary>Hint</summary>

`territory.reciprocal()` is an `ArealObjectDensity` again: one pack per territory. Multiply it by the area of the Veluwe. Only whole territories count.

</details>

<details>
<summary>The answer</summary>

1. One pack per 200 km² is 0.005 packs per km². On 1,100 km², that is 5.5, so 5 territories fit.
2. 2 territories of 400 km², or 13 of 80 km².
3. 157 km² for each pack. That is between 80 and 400, so the 7 packs fit, with small territories.

</details>

## Step 6: food or space?

Now compare your two answers.

1. Which limit comes first: the food, or the space?
2. The 7 real packs, with 5 wolves each: how many animals do they eat in a year? Which part of the new animals is that?
3. How many wolves live per km²? And how many prey animals are there for each wolf?

<details>
<summary>Hint</summary>

Two `ArealObjectDensity`s divided by each other give a `Dimensionless`: the area cancels out.

</details>

<details>
<summary>The answer</summary>

1. **The space.** The food is enough for about 21 packs, but only 5 to 7 territories fit.
2. 1,482 animals, which is 33% of the 4,545 new animals.
3. 0.032 wolves per km², and 191 prey animals for each wolf.

The forest managers of the Kroondomein Het Loo estimated that their wolves ate 25 to 40% of the new deer. Your 33% fits right in!

So the wolves eat only a part of the new animals. The rest is still hunted, or the herds would keep growing, as in step 4. Wolves fight over territory long before they run out of food.

</details>

One more thing to think about. In 2023, people counted 2,853 red deer. In 2025, only 1,822. Do you think that is because of the wolves? In one part of the Veluwe, the south-west, the wolves seem to kill more red deer than are born. There are now fewer red deer than the target, so hunting them has stopped there. How does that fit with your step 4?

## The real wolves, year by year

Nobody knows exactly how many wolves live in the Netherlands. Wolves walk far, and cross the border. BIJ12, the office that counts wolves and pays farmers for damage for the provinces, counts in three ways:

- **Wolves found by DNA:** every wolf that left hair, droppings or a bite with its DNA that year. Not every wolf leaves DNA, so there are more.
- **Packs:** a pair of wolves with their own territory. The first pack formed on the Veluwe in 2019.
- **Attacks on farm animals:** every report of dead or hurt farm animals where a wolf was the cause, or could not be ruled out. One attack can kill more than one animal. Nine out of ten attacks are on sheep.

| Year | Wolves found by DNA | Packs | Attacks on farm animals |
|---|---|---|---|
| 2015 | 1 | 0 | 4 |
| 2016 | 1 | 0 | 0 |
| 2017 | 3 | 0 | 9 |
| 2018 | 9 | 0 | 44 |
| 2019 | 8 | 1 | 25 |
| 2020 | 13 | 1 | 96 |
| 2021 | 23 | 1 | 117 |
| 2022 | 45 | 4 | 312 |
| 2023 | 73 | 9 | 427 |
| 2024 | 101 | 11 | 804 |
| 2025 | 131 | 14 | 1,114 |

Some things to know about these numbers:

- **How many wolves really?** In 2024, BIJ12 estimated 104 to 124 wolves in the Netherlands: 24 adults with a territory, 17 to 26 young wolves of one year old, 55 to 62 pups, and 8 to 12 wolves that roam around.
- **How many on the Veluwe?** BIJ12 says 7 of the 14 packs of 2025 live on the Veluwe. The province of Gelderland wrote in 2026 that "more than a hundred wolves" live on the Veluwe, in "at least nine packs". The two don't draw the border of the Veluwe in the same place. Our model has 7 packs of 5, so 35 wolves.
- **Fences:** of the 1,114 attacks in 2025, 81 were on animals behind a fence as BIJ12 advises. In 988 attacks, there was no such fence.

**Who says it?** Wolves are a subject that people feel strongly about. Some people who explain wolves in the news also want wolves in the Netherlands. Others, such as some farmers and hunters, want fewer of them, or none. That doesn't make their numbers wrong. But always ask where a number comes from, and who measured it. The numbers in this table come from BIJ12, which counts wolves and handles the damage for the provinces.

**Is it a good idea to have wolves in the Netherlands?** This exercise can't decide that for you. But it can help you think about it with numbers instead of feelings. Use what you calculated: how many wolves the prey can feed (step 3), how much space a pack needs (step 5), and how fast the wolves and the attacks grow (this table). Which numbers would you still need to decide? Think of how many sheep die in one attack, what the damage costs, how many deer and boar are shot by hunters, and how often people meet a wolf.

## How sure is this?

- **From real sources:** the spring counts, the roe deer per hectare, how much wolves eat and kill in Poland, the sizes of territories, and the number of packs. But counts are never exact. Since the wolves came, people see deer less often, so they may miss some.
- **Our choice:** 1,100 km² for the Veluwe (Wikipedia also gives 912 km²), half of the roe deer are does, 130% for the wild boar, and 5 wolves in every pack. The pack on the Kroondomein Het Loo had 10 to 13 wolves in spring. We also chose that wolves on the Veluwe eat as much as wolves in Poland, and we put all prey together in one group, although wild boar grow much faster than red deer.

**Left out:**

- Hunting, and deer and boar that are killed by cars.
- Fallow deer. Only 293 were counted in 2025.
- Sheep and other farm animals, and animals that wolves kill but don't eat.
- Young wolves that live alone.

So "21.5 packs" is not exact at all. With other acorns or larger packs, it can be 7 or 29. But in a normal year, with normal packs, the space runs out long before the food.

## Extra challenges

**A year without acorns.** After a year with few acorns, wild boar can have almost no young. Use 0% for the wild boar. How many packs can the food feed now? Compare that with the 7 real packs.

<details>
<summary>The answer</summary>

Only 1,409 animals are born, enough for **6.7 packs**. The 7 real packs eat 105% of that, so the herds get a little smaller. One such year is no problem. Many of them in a row would be.

</details>

**A year with many acorns.** Use 200% for the wild boar. How many packs now?

<details>
<summary>The answer</summary>

**29.4 packs**. So the food of the wolves depends on the trees!

</details>

**Big packs.** Use 13 wolves per pack, as on the Kroondomein Het Loo. How many packs can the food feed? And which part of the new animals do 7 of those packs eat?

<details>
<summary>The answer</summary>

**8.3 packs**, and 7 of them eat **85%** of the new animals. So "how many packs" is only half of the question. You also have to know how large they are.

</details>

**Three herds.** Make the model of step 4 with three separate herds, each with its own growth. Let the wolves take 60% of their prey from the wild boar, 18% from the red deer and 16% from the roe deer. Which herd is gone first with 25 packs?

<details>
<summary>The answer</summary>

**The red deer**, after 4 years. The wild boar are gone after 6 years, and the roe deer stay.

The red deer can feed only 14.3 packs, the wild boar 24.7, and the roe deer 25.5. If you put all animals together, as in step 4, you don't see that. A total can hide that one of its parts is in trouble.

</details>

**More than a hundred wolves.** The province counts more than 100 wolves on the Veluwe. Use 100 wolves instead of 7 packs of 5 in step 6. Which part of the new animals do they eat now? Why could the real part be lower? Think of the pups.

<details>
<summary>The answer</summary>

4,234 animals: **93%** of the new ones. But in a count of all wolves, many are pups, and those eat less than an adult. The 5.58 kg a day is for an average wolf in Poland.

</details>

**The real wolves in a chart.** Put the table of the real wolves in a `SimpleChart`, with one line for the wolves found by DNA and one for the attacks. By how many percent did each grow every year from 2021 to 2025? Do they grow at the same speed?

<details>
<summary>The answer</summary>

The wolves grew by **54%** a year, and the attacks by **76%** a year. So the attacks grew faster. The table doesn't tell you why. Which reasons can you think of, and how could you check them?

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The Veluwe:** [Veluwe](https://en.wikipedia.org/wiki/Veluwe) on Wikipedia.
- **When the wolves came:** [Ruimtelijke analyse van schade aan vee door wolvenaanvallen in Nederland](https://edepot.wur.nl/703382), Wageningen Environmental Research (2026).
- **The counts, the roe deer and the young:** [Faunabeheerplan Grote Hoefdieren Gelderland 2026-2032](https://repository.officiele-overheidspublicaties.nl/externebijlagen/exb-2026-4780/currentItem), Faunabeheereenheid Gelderland.
- **How fast red deer and wild boar grow:** [Nieuwsbrief 39](https://repository.officiele-overheidspublicaties.nl/externebijlagen/exb-2015-2772/currentItem), Vereniging Wildbeheer Veluwe (2013).
- **What a wolf eats and kills:** [Kill rates and predation by wolves on ungulate populations in Białowieża Primeval Forest (Poland)](https://doi.org/10.2307/3071948) (2002).
- **The sheep:** [41 schapen dood op heide in Ede, vermoedelijk door wolvenaanval](https://nos.nl/l/2530250), NOS (2024), and [Wolf springt vele malen over wolfwerend hek en doodt tientallen schapen](https://nos.nl/l/2580209), NOS (2025).
- **Surplus killing:** [What is surplus killing, and why do wolves do it?](https://wolf.org/wolf-info/factsvsfiction/what-is-surplus-killing/), International Wolf Center (2023), with a quote from the book *Wolves* by L. David Mech and Luigi Boitani (2003).
- **Few sheep in the droppings:** [Wolf eet vooral wilde zwijnen en herten, schapen beperkt op het menu](https://nos.nl/l/2567999), NOS (2025).
- **Packs and territories:** [Habitatgeschiktheid voor de wolf in Nederland](https://edepot.wur.nl/654770), Wageningen Environmental Research (2024).
- **Seven packs on the Veluwe:** [NOS](https://nos.nl/l/2520909) (2024).
- **The real wolves, year by year:** [Jaarrapportage Wolven 2025](https://publicaties.bij12.nl/jaarrapportage-wolven-2025/samenvatting), BIJ12 (2026): the wolves found by DNA, the 14 packs, and the attacks and fences on the page [Afhandeling veeschade](https://publicaties.bij12.nl/jaarrapportage-wolven-2025/afhandeling-veeschade). The packs of 2019 to 2024 and the estimate of 104 to 124 wolves: [Voortgangsrapportage wolf](https://publicaties.bij12.nl/voortgangsrapportage-wolf-24-september-2024/samenvatting), BIJ12 (2024).
- **More than a hundred wolves on the Veluwe:** [Beleidsregel Aversieve conditionering wolf Gelderland 2026](https://zoek.officielebekendmakingen.nl/prb-2026-12090.html), Provincie Gelderland (2026).
- **The droppings, the 25 to 40%, and the big pack:** [Faunabeheerplan Kroondomein Het Loo 2025-2030](https://cms.kroondomeinhetloo.nl/documents/11/Faunabeheerplan_KDHL_2025-2030_website.pdf).

**Next:** [Is your coffee still awake when you go to bed?](caffeine_at_night.md)
