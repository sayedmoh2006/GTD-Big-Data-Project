import csv
import os

input_file = os.path.expanduser(
    "~/gtd_project/data/globalterrorismdb_0718dist.csv"
)

output_file = os.path.expanduser(
    "~/gtd_project/data/gtd_clean.tsv"
)

total_records = 0
valid_records = 0

with open(input_file, "rb") as csvfile:
    reader = csv.DictReader(csvfile)

    with open(output_file, "w") as outfile:

        for row in reader:
            total_records += 1

            year = row.get("iyear", "").strip()
            killed = row.get("nkill", "").strip()
            wounded = row.get("nwound", "").strip()

            if not year:
                continue

            try:
                year = int(year)
                killed = int(float(killed)) if killed else 0
                wounded = int(float(wounded)) if wounded else 0

                outfile.write(
                    "%d\t%d\t%d\n" %
                    (year, killed, wounded)
                )

                valid_records += 1

            except (ValueError, TypeError):
                continue

print "Total records processed:", total_records
print "Valid records written:", valid_records
print "Output file:", output_file