# The penguins near Palmer Station

- **What:** the beak, the flipper and the mass of 344 penguins of three species, in the summers of 2007, 2008 and 2009: `penguins.csv`
- **Made by:** Kristen Gorman and the scientists of the [Palmer Station Long Term Ecological Research Program](https://pallter.marine.rutgers.edu/) in Antarctica. Allison Horst, Alison Hill and Kristen Gorman put the numbers together in the R package [palmerpenguins](https://allisonhorst.github.io/palmerpenguins/)
- **License:** CC0, so you may do anything with it. The full text is in [LICENSE.md](LICENSE.md)
- **How to thank them:** you don't have to, but we do: "Kristen Gorman, Palmer Station LTER, and palmerpenguins." The study is [Gorman, Williams and Fraser, 2014](https://doi.org/10.1371/journal.pone.0090081)
- **From:** [penguins_raw.csv](https://github.com/allisonhorst/palmerpenguins/blob/main/inst/extdata/penguins_raw.csv), downloaded on 29 December 2026
- **What we changed:** the program [penguins.py](../../../../../../tools/penguins.py) keeps the species, the island, the year, the four measurements, the sex and the remarks. It leaves out the numbers of the nests, the date of the egg and what the blood told about the food. We didn't correct or fill in anything: `NA` is there too, and it means that nobody knows.
- **Good to know:** 11 penguins miss something, 19 values together. Two of them were not measured at all, and of nine others, only the sex is missing. The remarks tell why. The scientists only caught adults with a nest, two for every nest, and only near one station. In their list, the beak is called *culmen*, and its thickness *depth*.
