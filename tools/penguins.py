"""Makes the data for the exercise about the penguins: penguins.csv, in src/main/resources/data/antarctica/palmer-station.

    python3 tools/penguins.py

You need Python 3.9 or newer, and nothing else.
"""
import csv
import io
import pathlib
import urllib.request

DATA = pathlib.Path(__file__).parent.parent / "src/main/resources/data/antarctica/palmer-station"
SOURCE = "https://raw.githubusercontent.com/allisonhorst/palmerpenguins/main/inst/extdata/penguins_raw.csv"
NUMBERS = ["Culmen Length (mm)", "Culmen Depth (mm)", "Flipper Length (mm)", "Body Mass (g)"]


def download():
    request = urllib.request.Request(SOURCE, headers={"User-Agent": "education-exercise-builder/1.0"})
    with urllib.request.urlopen(request) as answer:
        return list(csv.DictReader(io.StringIO(answer.read().decode("utf-8"))))


def line(row):
    # "Adelie Penguin (Pygoscelis adeliae)" becomes Adelie, and the date of the egg becomes a year
    parts = [row["Species"].split()[0], row["Island"], row["Date Egg"][:4]] + [row[name] for name in NUMBERS]
    parts += [row["Sex"], row["Comments"]]
    assert not any("," in part for part in parts), "A comma in a value would break the file"
    return ", ".join(parts)


def main():
    rows = download()
    lines = ["# Penguins near Palmer Station in Antarctica, measured by Kristen Gorman and others: see SOURCE.md.",
             "# On every line: species, island, year, length and thickness of the beak and length of the flipper in millimeters,",
             "# mass in grams, sex, and what the scientists wrote down about this penguin. NA means: not known, or nothing written."]
    lines += [line(row) for row in rows]
    DATA.mkdir(parents=True, exist_ok=True)
    file = DATA / "penguins.csv"
    file.write_text("\n".join(lines) + "\n", encoding="utf-8")
    print(file.name, len(rows), "penguins,", file.stat().st_size, "bytes")


if __name__ == "__main__":
    main()
