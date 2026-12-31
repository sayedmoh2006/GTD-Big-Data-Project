import csv
import os

input_file = os.path.expanduser(
    "~/gtd_project/data/globalterrorismdb_0718dist.csv"
)

output_file = os.path.expanduser(
    "~/gtd_project/data/gtd_analysis.tsv"
)

total_records = 0
valid_records = 0

def clean_text(value):
    if value is None:
        return "Unknown"

    value = value.strip()

    if not value:
        return "Unknown"

    value = value.replace("\t", " ")
    value = value.replace("\n", " ")
    value = value.replace("\r", " ")

    return value


def clean_casualty(value):
    try:
        number = int(float(value))

        if number < 0:
            return 0

        return number

    except (ValueError, TypeError):
        return 0


with open(input_file, "rb") as csvfile:
    reader = csv.DictReader(csvfile)

    with open(output_file, "w") as outfile:

        for row in reader:
            total_records += 1

            try:
                year = int(row.get("iyear", ""))

                country = clean_text(row.get("country_txt"))
                region = clean_text(row.get("region_txt"))
                attack_type = clean_text(
                    row.get("attacktype1_txt")
                )

                killed = clean_casualty(
                    row.get("nkill")
                )

                wounded = clean_casualty(
                    row.get("nwound")
                )

                outfile.write(
                    "%d\t%s\t%s\t%s\t%d\t%d\n" %
                    (
                        year,
                        country,
                        region,
                        attack_type,
                        killed,
                        wounded
                    )
                )

                valid_records += 1

            except (ValueError, TypeError):
                continue


print "Total records processed:", total_records
print "Valid records written:", valid_records
print "Output file:", output_file