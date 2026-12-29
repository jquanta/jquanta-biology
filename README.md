# JQuanta Biology

**Your body and your cells in numbers, in Java.** This project has just started, next to [JQuanta Physics](https://jquanta.dev/physics/), [JQuanta Chemistry](https://jquanta.dev/chemistry/) and [JQuanta Maths](https://jquanta.dev/maths/). Part of [Learn and play with science, in Java](https://jquanta.dev/).

| Exercise | Level | The question |
|---|---|---|
| [Blood cells](docs/blood_cells.md) | 1 | How many new ones do you make every second? |
| [A billion bacteria](docs/a_billion_bacteria.md) | 1 | When does one bacterium become a billion, and what stops it? |
| [Why do you have a heart?](docs/why_do_you_have_a_heart.md) | 1 | Oxygen can travel by itself. So what is a heart for? |
| [The stubbed toe](docs/the_stubbed_toe.md) | 1 | Why do you feel the bump first, and the pain later? |
| [Your brain](docs/the_brain.md) | 1 | Does it really run on 20 watts? |
| [A lifetime of breaths](docs/a_lifetime_of_breaths.md) | 1 | How much air do you breathe, and how many trees do you need for it? |
| [A drop of canal water](docs/a_drop_of_canal_water.md) | 1 | What did Van Leeuwenhoek see in it, and how much of it? |
| [The giraffe](docs/the_giraffe.md) | 2 | How does blood get to a head that is so high? |
| [Read the DNA](docs/read_the_dna.md) | 2 | What happens if one letter of a gene changes? |
| [The wolves](docs/wolves_of_the_veluwe.md) | 2 | How many wolves can the Veluwe feed? |
| [Caffeine at night](docs/caffeine_at_night.md) | 2 | Is your coffee still awake when you go to bed? |
| [Leaves or solar panels](docs/leaves_or_solar_panels.md) | 2 | Which one keeps more of the sunlight? |
| [Which penguin is this?](docs/which_penguin_is_this.md) | 2 | Can your program tell the species, from the numbers alone? |
| [The hummingbird](docs/the_hummingbird.md) | 3 | How does it survive a cold night on a quarter of a gram of fat? |
| [The peppered moth](docs/the_peppered_moth.md) | 3 | Can hungry birds change the color of a species in 50 years? |
| [From shrew to blue whale](docs/from_shrew_to_whale.md) | 3 | Does every animal get the same number of heartbeats? |

- **Start:** open `src/main/java/jquanta/biology/exercises/level1/BloodCells.java`. You need Java 25 or newer.
- **To check that everything works:** `./mvnw test` in a terminal, or `.\mvnw test` on Windows. You need only Java: it gets Maven for you.
- **Go on:** measles at a school, flattening the curve, and bacteria that beat a drug are now in [JQuanta Health](https://jquanta.dev/health/).
- **Solutions:** on the branch `solutions`, with their tests.
- **Real data:** 344 penguins that scientists measured in Antarctica are in `src/main/resources/data`, with the [source](src/main/resources/data/antarctica/palmer-station/SOURCE.md) and the license (CC0) next to them. The program in `tools` made the file.
- **After changing the text:** `sh make-html.sh` makes the page again.

Free to use, change and share under the [BSD 3-Clause license](LICENSE).
