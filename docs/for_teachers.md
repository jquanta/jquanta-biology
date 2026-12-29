# For teachers: choose a biology exercise

**Eighteen exercises in which students discover biology by programming it. This page helps you choose one, prepare it and discuss it.**

**Read first:** [For teachers and parents](https://jquanta.dev/docs/for_teachers.html) has everything that is the same for every subject: how you can help, how to install it, and what the three levels mean.

**On this page:** [Where to start](#where-to-start) · [What it covers](#what-it-covers) · [Choose an exercise](#choose-an-exercise) · [Do it for real](#do-it-for-real) · [Questions to discuss](#questions-to-discuss) · [Solutions and tests](#solutions-and-tests)

## Where to start

- **They are new to Java:** begin with [Blood cells](blood_cells.md). It is the only one with a program that is almost finished. A lifetime of breaths and A drop of canal water are a good next step: like Blood cells, they have tests that students switch on themselves.
- **They know some Java:** choose what fits your lesson. Read the DNA begins with the gene and the list of amino acids, and Your brain, A lifetime of breaths and A drop of canal water with the numbers and empty methods. The others start with an empty file.

## What it covers

The topics in this table are close to those of the [IB Diploma](https://www.ibo.org/globalassets/new-structure/recognition/pdfs/dp_sciences_biology_subject-brief_jan_2022_e.pdf), because schools in many countries use it. Your own curriculum may put them in another order. An exercise shows one part of a topic, and doesn't replace a chapter. There is no library for biology: students write every calculation themselves, with the units of DJUnits.

| Topic | Exercises |
|---|---|
| Cells, and how substances get in and out | [Why do you have a heart?](why_do_you_have_a_heart.md) |
| Blood, the heart and blood pressure | [Blood cells](blood_cells.md), [Why do you have a heart?](why_do_you_have_a_heart.md), [The giraffe](the_giraffe.md) |
| Breathing and oxygen | [A lifetime of breaths](a_lifetime_of_breaths.md) |
| Nerves and the brain | [The stubbed toe](the_stubbed_toe.md), [Your brain](the_brain.md) |
| Caffeine and half-life | [Caffeine at night](caffeine_at_night.md) |
| Energy and body heat | [Your brain](the_brain.md), [The hummingbird](the_hummingbird.md), [From shrew to blue whale](from_shrew_to_whale.md) |
| Bacteria, viruses and vaccination | [A billion bacteria](a_billion_bacteria.md), [A drop of canal water](a_drop_of_canal_water.md), [Measles at school](measles_at_school.md) |
| Epidemics and public health | [Measles at school](measles_at_school.md), [Flatten the curve](flatten_the_curve.md) |
| Antibiotics and resistance | [Bacteria that beat a drug](bacteria_that_beat_a_drug.md) |
| Photosynthesis | [Leaves or solar panels](leaves_or_solar_panels.md), [A lifetime of breaths](a_lifetime_of_breaths.md) |
| DNA, proteins and mutations | [Read the DNA](read_the_dna.md) |
| Inheritance and natural selection | [The peppered moth](the_peppered_moth.md), [Bacteria that beat a drug](bacteria_that_beat_a_drug.md) |
| Populations and ecosystems | [A billion bacteria](a_billion_bacteria.md), [The wolves](wolves_of_the_veluwe.md) |
| **Not yet** | Cell division, reproduction, hormones, digestion, the family tree of species, climate and biodiversity |

## Choose an exercise

*Maths* is what students need besides adding, subtracting, multiplying and dividing. Short on time? After the step in the last column, they have a complete result.

### Level 1: from about 13 years old

| Exercise | Biology | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. Blood cells](blood_cells.md) | Red blood cells, how the body replaces them | Methods, `return`, tests | Percentages, in step 5 | Step 3 |
| [2. A billion bacteria](a_billion_bacteria.md) | Growth of bacteria, food, hygiene | `while`, a chart | Powers, in step 4 | Step 3 |
| [3. Why do you have a heart?](why_do_you_have_a_heart.md) | Diffusion, blood flow, body shape | A loop in a loop, chance, own methods | Averages, squares | Step 3 |
| [4. The stubbed toe](the_stubbed_toe.md) | Nerves, touch and pain | An `enum` with a value, a loop | Nothing else | Step 2 |
| [5. Your brain](the_brain.md) | Energy use of the brain, glucose, growing up | Methods with quantities, two methods with the same name, an array and a loop, a chart | Percentages, per kilogram | Step 2 |
| [6. A lifetime of breaths](a_lifetime_of_breaths.md) | Breathing, oxygen, sport, trees | Methods with quantities, tests | Percentages | Step 3 |
| [7. A drop of canal water](a_drop_of_canal_water.md) | Bacteria, single-celled animals, the first microscopes | Methods with quantities, tests | Volumes, very large and small numbers | Step 3 |

**Do this first:** [The big drop](https://jquanta.dev/physics/exercises/docs/level-1/3_the_big_drop/the_big_drop.html) in JQuanta Physics before Why do you have a heart?, if simulations are new.

### Level 2: from about 15 years old

| Exercise | Biology | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. The giraffe](the_giraffe.md) | Blood pressure, adaptation | Small methods, a chart | Turning a formula around | Step 3 |
| [2. Measles at school](measles_at_school.md) | Contagion, vaccination, herd immunity | An `enum`, an array, a simulation with chance | Percentages, averages | Step 3 |
| [3. Read the DNA](read_the_dna.md) | Genes, proteins, mutations | An `enum`, a `record`, lists | Counting in groups of 4 and 16 | Step 3 |
| [4. The wolves](wolves_of_the_veluwe.md) | Predators and prey, how a herd grows, territories | Small methods, a loop over the years, a chart, an own unit | Densities per km², percentages, growth per year | Step 4 |
| [5. Caffeine at night](caffeine_at_night.md) | Half-life, concentration, sleep | Small methods, a chart, an own unit | Powers, and a logarithm in step 5 | Step 3 |
| [6. Leaves or solar panels](leaves_or_solar_panels.md) | Photosynthesis, glucose, energy | An array, a loop, small methods, a chart | Percentages | Step 3 |
| [7. Flatten the curve](flatten_the_curve.md) | Epidemics, contacts, intensive care | A `record`, a list, a function as a parameter, a chart | Percentages, growth in small steps | Step 3 |

**Do this first:** Why do you have a heart? before The giraffe. And Measles at school before Flatten the curve.

### Level 3: from about 17 years old

| Exercise | Biology | Java | Maths | Stop after |
|---|---|---|---|---|
| [1. The hummingbird](the_hummingbird.md) | Body heat, energy, torpor | Records, an enum, a simulation | Small steps in time | Step 3 |
| [2. The peppered moth](the_peppered_moth.md) | Natural selection, dominant genes | Records, enums, searching with a simulation | Chance, a square root, powers | Step 3 |
| [3. From shrew to blue whale](from_shrew_to_whale.md) | Metabolism, body size, heart rate, lifespan | Records, a list, functions as parameters, charts | Powers, logarithms, the best line through points | Step 3 |
| [4. Bacteria that beat a drug](bacteria_that_beat_a_drug.md) | Mutations, selection, resistance to antibiotics | A `record`, an `enum` with a value, a simulation with rare events, a chart | Chance, very small numbers, powers, a logarithm for the chart | Step 3 |

**Do these first:** Measles at school before The peppered moth. And The big drop before The hummingbird, if simulations are new. A billion bacteria is a good start for Caffeine at night: it doubles what the other one halves. A billion bacteria and The peppered moth both help with Bacteria that beat a drug. For how to read a medical test, see [Is the test right?](https://jquanta.dev/maths/exercises/docs/level-2/3_is_the_test_right/is_the_test_right.html) in JQuanta Maths.

## Do it for real

| Exercise | What you do | What you need |
|---|---|---|
| Blood cells | Count out 2.4 million: how long would you need, at one per second? | Calculator |
| A billion bacteria | Let dough rise, and measure its height every 10 minutes | Flour, yeast, water, a glass with a ruler |
| Why do you have a heart? | Watch a drop of ink spread in water that stands still, and in water that you stir | Two glasses, ink or food coloring |
| Why do you have a heart? | Measure your pulse, sitting still and after the stairs | Stopwatch |
| The giraffe | Suck up water through a long tube, higher and higher | A clean transparent tube of 2 meters, a bucket |
| The hummingbird | Fill a small and a large cup with warm water, and measure which one cools down faster | Two cups, a thermometer |
| The stubbed toe | Pass on a squeeze of the hand around a circle, and measure how long it takes | Stopwatch |
| Your brain | Weigh 10 sugar cubes, and find the kcal of a serving on a food label: how long would it keep your brain going? | Kitchen scale, sugar cubes, a food package |
| Measles at school | Play it with cards: everybody who is sick shows their card to three others. Who has a card that says immune? | A card for every student |
| The wolves | Draw the Veluwe on graph paper as 1,100 squares of 1 km², and cut out territories of 200 squares. How many fit, with no overlap? | Graph paper, scissors |
| The peppered moth | Hide light and dark pieces of paper on a newspaper. Who finds most in 10 seconds, and of which color? | Paper, newspaper |
| A lifetime of breaths | Breathe out into a large bag under water, or through a tube into an upside-down bottle full of water, and read how many liters one breath is | A bottle of 2 liters with marks, a clean tube for each student, a sink |
| A drop of canal water | Count how many drops go into 5 milliliters. How large is one drop? Look at pond water under a microscope | A pipette, a measuring cup, a microscope |
| Caffeine at night | Throw 80 coins, and take away all heads. Throw the rest again, and draw how many are left after each throw | 80 coins |
| Leaves or solar panels | Measure the shadow of a potted plant and of a solar garden lamp. Which one catches more light, and what does each do with it? | A plant, a solar lamp, graph paper |
| From shrew to blue whale | Build cubes of 1, 8 and 27 sugar cubes, and count the outsides. How much skin is there for each sugar cube? | 36 sugar cubes |
| Flatten the curve | Everybody writes a number on a card. One student is contagious for one round, and draws two numbers: those are contagious in the next round, if they were not before. Count them in each round, and draw the curve. Then do it again, and roll a die for every number: it only counts with 4, 5 or 6 | Cards, a die |
| Bacteria that beat a drug | Put 100 light beans and 2 dark ones in a bowl. Each round, take away half of the light ones, and double the dark ones. After how many rounds are most of them dark? | 100 light and 100 dark beans |

**Take care:** don't grow bacteria from hands or food without the rules and the equipment of your school. Somebody who may not do sports should not run up the stairs either. A pulse, a body mass and a blood pressure are personal, so let students decide if they want to share theirs. Example numbers work just as well. Nobody should hold their breath, or drink or bring caffeine for these exercises. Wash your hands after you touch water from a ditch or a canal, and keep it away from your mouth. Vaccinations and illnesses in the family are private. Some students lost somebody in the COVID-19 epidemic, had a hard time when schools were closed, or come from a family that thinks differently about vaccinations: keep to the numbers, and don't ask what they or their family did. A student in your class may have sickle cell disease, or know somebody who has. Don't ask about it, and use the numbers of the exercise. Food, eating and body mass are personal: let students use the numbers of the exercise, and don't let them compare their own meals or weight. Wolves are a heated subject, also for farmers who lost animals to wolves: let students give arguments, and keep to the numbers.

## Questions to discuss

- **Blood cells, step 4:** the calculation says 12 days, and real life says 36. What is missing in the model?
- **A billion bacteria, step 2:** the program says that bacteria are heavier than the Earth after two days. The calculation is right. So what is wrong?
- **A billion bacteria, step 3:** what other things grow like this, and what stops them?
- **Why do you have a heart?, step 1:** every molecule moves by chance. How can the average still be so exact?
- **Why do you have a heart?, step 4:** insects have no lungs, but tiny tubes that bring air to their cells. What does that have to do with their size?
- **Your brain, step 5:** the brain of a child of 4 is smaller than an adult's, but uses almost twice as many watts. What is it busy with?
- **The giraffe, step 3:** a longer neck is useless without a stronger heart. How can both have changed at the same time?
- **The giraffe, step 5:** scientists don't agree about the dinosaurs. What would you need to know to decide?
- **The hummingbird, step 5:** the program says that torpor at sunset is always best, and real birds don't do it. What does the program not know?
- **Measles at school, step 5:** in many countries, fewer than 95% are vaccinated. Why can it take years before there is an outbreak?
- **Measles at school, step 6:** most of the sick students had been vaccinated. Why does that not mean that the vaccine doesn't work?
- **Read the DNA, step 3:** the same changed letter can make people ill, and protect them. How can that be?
- **The wolves, step 2:** near Ede, 41 sheep were killed in one night, but a wolf kills only 0.116 animals a day in the forest. Why can both be true? And what does that mean for a farmer, and for our model?
- **The wolves, step 4:** with only one pack too many, the program eats all prey in 8 years. Why does that not happen on the real Veluwe?
- **The wolves, step 6:** the food is enough for 21 packs, but there are only 7. What else decides how many wolves live in an area?
- **The wolves, the real wolves:** who made each number on the page: scientists, the government, farmers or hunters? Does it matter who says it, if the number was measured? And which numbers would you need to decide if wolves belong in the Netherlands?
- **The peppered moth, step 3:** why does the answer depend so much on the last few percent?
- **The peppered moth, step 5:** no moth ever changed its color. So what did change?
- **A lifetime of breaths, step 5:** you need the oxygen of about ten medium trees. So why don't we run out of oxygen when a tree is cut down?
- **A drop of canal water, step 4:** 12 times as wide is 1,728 times as big. Where else do people mix up those two?
- **A drop of canal water, step 5:** Van Leeuwenhoek wrote a lower number than he had calculated. Would a scientist do that today? Should they?
- **Caffeine at night, step 2:** after the same cup, one person has six times as much caffeine left as another. What does that mean for advice such as "no coffee after 15:00"?
- **Leaves or solar panels, step 3:** a panel keeps 31 times as much energy as corn. Should farmers put panels on their fields?
- **From shrew to blue whale, step 3:** without one animal, the slope is close to 3/4, and without another one it is close to 2/3. How many animals do you need before you believe a law?
- **From shrew to blue whale, step 5:** large animals have slow hearts and long lives. How could you find out if the one causes the other?
- **Flatten the curve, step 3:** with 25% fewer contacts, the peak is 40% lower, but only 17% fewer people get infected. Is that worth it? What does it depend on?
- **Flatten the curve, step 4:** on the day when people should start, almost nobody is in the hospital yet. How would you convince them?
- **Flatten the curve, what really happened:** the program counts beds, but not what closing a school does to students. What else would you want to count before you decide?
- **Bacteria that beat a drug, step 1:** the resistant bacteria are there before the drug. So why do people say that the drug *makes* bacteria resistant?
- **Bacteria that beat a drug, step 4:** two drugs at once are much better than one after the other. Where else does that idea work?
- **Bacteria that beat a drug, step 5:** for one patient, an antibiotic can be useful, and for everybody together, it's better to use fewer. Who should decide?

## Solutions and tests

The complete programs are on the branch `solutions`: [see the solutions](https://github.com/jquanta/jquanta-biology/tree/solutions/src/main/java/jquanta/biology/exercises), in a folder for each level, [see their tests](https://github.com/jquanta/jquanta-biology/tree/solutions/src/test/java/jquanta/biology/exercises), or [download everything](https://github.com/jquanta/jquanta-biology/archive/refs/heads/solutions.zip) to run them yourself.

**Tests for students:** Blood cells, A lifetime of breaths and A drop of canal water come with tests that students switch on themselves.
