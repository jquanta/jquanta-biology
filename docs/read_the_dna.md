# What does your DNA say?

**Your DNA is a text with only four letters. Write a program that can read it, and find the one letter that makes people ill.**

![The letters of DNA, three by three. Every three letters are one amino acid. What happens if one letter is different?](dna.svg)

- **Level:** 2, from about 15 years old
- **Biology:** genes, proteins and mutations
- **Java:** an `enum`, a `record` and lists
- **You get:** a file with a real human gene, and a finished `enum` with the amino acids

## The biology: from letters to a protein

DNA is a very long chain of four building blocks, with the letters A, C, G and T. A *gene* is a piece of it, with the recipe for a *protein*. Proteins do most of the work in your body.

A protein is a chain as well, of *amino acids*. There are 20 kinds. Your cells read a gene three letters at a time. Such a group is a *codon*:

- `ATG` means methionine. Most proteins begin with it.
- `GAG` means glutamic acid.
- `TAA` means: stop, the protein is finished.

It took scientists until the 1960s to find out what all the codons mean. Almost all living things use the same code: you, a tree, and the bacteria in your gut.

**Guess first:** take a gene, and change one letter by chance. How often does that change *nothing* in the protein: **never**, in about **a quarter** of all cases, or in about **half**?

## Step 1: letters that can't be wrong

Open `src/main/java/jquanta/biology/exercises/level2/ReadTheDna.java`. In [`GENE`](https://github.com/jquanta/jquanta-biology/blob/master/src/main/java/jquanta/biology/exercises/level2/ReadTheDna.java#L11-L19), you find the human gene for a part of *hemoglobin*, the protein that makes your blood red and carries oxygen.

It's a `String`, so it could also contain an X, or a smiley. Make a type with only the four letters, and turn the text into a `List<Base>`:

```java
enum Base { T, C, A, G }
```

How many letters does the gene have? What happens if there is an X in the text?

<details>
<summary>Hint: from a letter to a Base</summary>

Java makes a method for you: `Base.valueOf("A")` gives you `Base.A`. It wants a `String`, so make one from your `char` with `String.valueOf(letter)`.

</details>

<details>
<summary>The answer</summary>

444 letters. With an X, your program stops with an `IllegalArgumentException`. That is good: a mistake in the text can't quietly become a mistake in your answer.

</details>

## Step 2: read the gene

Translate the gene into a list of amino acids, until it says stop. [`AminoAcid`](https://github.com/jquanta/jquanta-biology/blob/master/src/main/java/jquanta/biology/exercises/level2/AminoAcid.java) is finished, and contains all 20 of them, and `STOP`.

In [`CODE`](https://github.com/jquanta/jquanta-biology/blob/master/src/main/java/jquanta/biology/exercises/level2/ReadTheDna.java#L22), you find what all 64 codons mean, one letter for each. They are in order: TTT, TTC, TTA, TTG, TCT and so on, to GGG. `AminoAcid.of('F')` turns such a letter into an amino acid.

<details>
<summary>Hint: a good design</summary>

Three bases belong together, so a `record` fits. It can tell you itself which amino acid it means:

```java
record Codon(Base first, Base second, Base third) {

    AminoAcid aminoAcid() {
        // Your calculation
    }
}
```

</details>

<details>
<summary>Hint: which place in CODE?</summary>

The order is the same as in `enum Base { T, C, A, G }`. `first.ordinal()` gives you 0 for T, 1 for C, 2 for A and 3 for G.

The third letter changes at every place, the second one after every 4 places, and the first one after every 16.

</details>

<details>
<summary>The answer</summary>

**147** amino acids. That is exactly what the databases of biologists say. The first ones are:

methionine, valine, histidine, leucine, threonine, proline, glutamic acid, glutamic acid, lysine

Do you get something else? Then check your calculation with `ATG`, which must be methionine.

</details>

## Step 3: one other letter

Some people are born with *sickle cell disease*. In their gene, letter 20 is a T instead of an A. Change it in a copy of your list, and compare the two proteins. What is different?

<details>
<summary>Hint</summary>

A list starts to count at 0, so letter 20 is at place 19.

</details>

<details>
<summary>The answer</summary>

Only amino acid 7 of the 147. It was glutamic acid, and is now **valine**.

Books often call it number 6. They don't count the methionine at the start, because the body cuts it off later.

</details>

One letter of 444, and one amino acid of 147. But it makes the hemoglobin stick together, so the round red blood cells bend into the shape of a sickle. They break sooner, and can block small blood vessels. That hurts, and can be dangerous.

You have two copies of this gene: one from your mother, and one from your father. With one changed copy, people usually don't notice it. They are even better protected against malaria. That is why the changed letter is found most in places where malaria is common.

## Step 4: all possible mistakes

Such a changed letter is a *mutation*. Is every mutation that bad? You can try all of them: 444 letters, and 3 other letters for each. That is 1332 mutations. What happens to the protein?

1. nothing
2. one other amino acid
3. the protein stops too early
4. the protein goes on too long

Look back at your guess. How many do nothing?

<details>
<summary>The answer</summary>

| What happens | Mutations | Part |
|---|---|---|
| Nothing | 325 | **24.4%** |
| One other amino acid | 966 | 72.5% |
| It stops too early | 34 | 2.6% |
| It goes on too long | 7 | 0.5% |

So about **a quarter** of all mistakes do nothing.

</details>

How can a changed letter do nothing?

<details>
<summary>The answer</summary>

There are 64 codons, but only 20 amino acids. So many codons mean the same: `GAA` and `GAG` are both glutamic acid. Print the codons for each amino acid. Which of the three letters matters least?

It's the third one. Of the 325 mutations that do nothing, 306 change the third letter of a codon. The code of life can take some mistakes.

</details>

And one other amino acid is often not a problem either. But your program can't see that. For that, you need to know what shape the protein gets.

## Step 5: a letter is missing

Now take out letter 20, instead of changing it. What happens?

<details>
<summary>The answer</summary>

Only 18 amino acids are left, and from number 7, all of them are different. All letters after the gap move one place, so every codon is read wrongly. Soon there is a codon that happens to mean stop.

Compare: THE CAT ATE THE RAT. Take out the first C, and read three by three: THE ATA TET HER AT.

</details>

## Step 6: how long is your DNA?

Two letters in DNA are 0.34 nanometers apart (`Length.Unit.nm`). How long is this gene? And how long is all the DNA in one of your cells, with 6.2 billion letters?

<details>
<summary>The answer</summary>

The gene is 151 nanometers long. All DNA in one cell together is **2.1 meters**, longer than you are. And it fits in a cell that you can't even see!

</details>

## How sure is this?

- **Exact:** the counting. Your program tried every single mutation.
- **From real sources:** the gene, the code, and the size of your DNA. This is the real gene of a human.
- **Our choice:** every mutation is equally likely. In real life, some happen more often than others.

**Left out:**

- In your DNA, this gene is in three pieces, with other text in between. The cell cuts that out first. `GENE` is the text after the cutting.
- Your program doesn't know what a protein does. It can't tell you which of the 966 changes make somebody ill.

The 24.4% is only for this gene. Another gene gives another number, but the reason stays the same: many codons mean the same thing.

## Extra challenges

**Write your name.** `M`, `A`, `R` and `K` are all letters of amino acids. Find codons for them, and you have a piece of DNA that says MARK. Which names are impossible?

<details>
<summary>The answer</summary>

For example `ATG GCT CGT AAA`. There are more good answers, because most amino acids have several codons.

A name is impossible if it has a **B, J, O, U, X or Z**. No amino acid in your list has one of those letters. So ANNA and DAVID work, but JOB doesn't.

</details>

**The letter next to it.** Some people have an A instead of a G at letter 19. Which amino acid changes into what? Is it the same one as in sickle cell disease?

<details>
<summary>The answer</summary>

It is the same amino acid, number 7. But glutamic acid now becomes **lysine**, and not valine.

This is called *hemoglobin C*. People with one copy don't notice it. People with two copies usually only have a mild anemia: a bit too few red blood cells. So it matters *what* the amino acid changes into.

</details>

**Two letters at once.** If two letters next to each other both change, how often does nothing happen?

<details>
<summary>The answer</summary>

Only in 43 of the 3,987 cases: **1.1%**. The third letter of a codon often doesn't matter, but now one of its neighbors changes too.

</details>

Finished, or really stuck? There is a solution as well, on the branch `solutions`. Ask your parent or teacher.

## Where this comes from

- **The gene:** [HBB, NM_000518](https://www.ncbi.nlm.nih.gov/nuccore/NM_000518.5), from the database of the National Center for Biotechnology Information.
- **The code, and who discovered it:** [Genetic code](https://en.wikipedia.org/wiki/Genetic_code) on Wikipedia.
- **Sickle cell disease and malaria:** [Sickle cell disease](https://en.wikipedia.org/wiki/Sickle_cell_disease) on Wikipedia, and [the protection against malaria](https://pmc.ncbi.nlm.nih.gov/articles/PMC4512610/) (2015).
- **The other letter at place 19:** [Hemoglobin C](https://en.wikipedia.org/wiki/Hemoglobin_C) on Wikipedia.
- **The number of letters in a cell:** [Human genome](https://en.wikipedia.org/wiki/Human_genome) on Wikipedia.
- **The distance between two letters:** [Base pair](https://en.wikipedia.org/wiki/Base_pair) on Wikipedia.

**Next:** [How many wolves can the Veluwe feed?](wolves_of_the_veluwe.md)
