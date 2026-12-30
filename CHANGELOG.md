# What changed

Every version of JQuanta Biology, newest first. The version on top, with "Not released yet", is the one that is being made: add a line there for every change that you notice when you use it. Start a version with one sentence that sums it up: the page Development shows it on the line of that version.

## 0.3.0

Not released yet.

Our first exercise with real data: 344 penguins from Antarctica.

### The exercises

- New in level 2: Which penguin is this? Your program learns to tell three species apart, from the length of a beak and a wing. Some numbers are missing, so you also find out if you can trust the others. With tests that you switch on yourself.
- We read all 16 exercises again, and checked every number and every source. They all have a guess at the start now, a part that tells you how sure the answer is, answers to the extra challenges, and a line that tells you where to find the solution.
- Caffeine at night: a cup of coffee has 60 mg of caffeine now, and no longer 85. The Dutch nutrition center changed its number, and its advice for children and teenagers. So all answers about coffee are new.
- The wolves: with three separate herds, you find out that the red deer are in trouble first.
- The hummingbird: does a short nap save fat? The answer is in a table now.
- From shrew to blue whale: how often does your own heart beat in 80 years?
- On two exercise pages, the names of data and of ready-made code are links now. One click shows you the numbers or the code on GitHub.

### Uses

- JQuanta Common 0.7.0: you can zoom in on the charts, with the wheel of your mouse, the keys, or the buttons below it. In your own programs, you can use its new animations and maps.

## 0.2.0 (29 December 2026)

Seven new exercises, from a drop of canal water to the wolves of the Veluwe.

### The exercises

- New in level 1: Your brain. How many watts does your brain use, and how much of your energy goes to it while you grow up?
- New in level 2: The wolves. How many wolves can the Veluwe feed? The first exercise that uses `ArealObjectDensity`, for animals per square kilometer.
- New in level 1: A lifetime of breaths. How much air do you breathe in your life, and how many trees do you need for the oxygen? With tests that you switch on yourself.
- New in level 1: A drop of canal water. How many bacteria live in one drop, and how wide does it look at 250 times? You also redo a calculation that Antonie van Leeuwenhoek made in 1680. With tests that you switch on yourself.
- New in level 2: Caffeine at night. How much of your coffee is still in your body when you go to bed?
- New in level 2: Leaves or solar panels. Which part of the sunlight does a field of corn keep?
- New in level 3: From shrew to blue whale. Fit a line through seven animals, and find out if they all get the same number of heartbeats.
- Measles at school, Flatten the curve and Bacteria that beat a drug are now in [JQuanta Health](https://jquanta.dev/health/), a new part about public health. The old addresses lead you there. A billion bacteria shows you how to go on, and the homepage has a new part, Take it further.

### The website

- [For teachers](https://jquanta.dev/biology/docs/for_teachers.html) shows which topics the exercises cover, and which ones are not there yet. What is the same for every subject moved to [For teachers and parents](https://jquanta.dev/docs/for_teachers.html).

### Uses

- You no longer need to install Maven. `./mvnw test`, or `.\mvnw test` on Windows, gets it for you and checks that everything works.

## 0.1.0 (23 December 2026)

The first version: 9 exercises.

### The exercises

- 9 exercises: 4 in level 1 (from about 13 years old), 3 in level 2 (from about 15) and 2 in level 3 (from about 17).
- The answers and their tests are on the branch `solutions`.

### Uses

- Java 25, DJUnits 6.1.0, and JQuanta Common 0.3.0 for the charts.
