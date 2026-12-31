import java.io.IOException;

import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class GTDMapper
    extends Mapper<LongWritable, Text, Text, Text> {

    private Text yearKey = new Text();
    private Text casualtyValues = new Text();

    @Override
    public void map(
        LongWritable key,
        Text value,
        Context context
    ) throws IOException, InterruptedException {

        String line = value.toString().trim();

        if (line.isEmpty()) {
            return;
        }

        String[] fields = line.split("\\t");

        if (fields.length != 3) {
            return;
        }

        try {
            int year = Integer.parseInt(fields[0]);
            int killed = Integer.parseInt(fields[1]);
            int wounded = Integer.parseInt(fields[2]);

            yearKey.set(String.valueOf(year));

            casualtyValues.set(
                killed + "\t" + wounded
            );

            context.write(yearKey, casualtyValues);

        } catch (NumberFormatException e) {
            // Skip records containing invalid numeric values.
        }
    }
}
