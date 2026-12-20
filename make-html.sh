#!/bin/sh
# Creates the .html version of the exercise. Needs pandoc (https://pandoc.org)
set -e
cd "$(dirname "$0")/docs"
for md in *.md; do
    pandoc --from gfm --to html5 --standalone --embed-resources --css exercise.css --variable lang=en \
           --metadata pagetitle="$(sed -n '1s/^# //p' "$md")" --output "${md%.md}.html" "$md"
done
