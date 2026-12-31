import java.io.IOException;

import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class GTDReducer
    extends Reducer<Text, Text, Text, Text> {

    private Text result = new Text();

    @Override
    public void reduce(
        Text key,
        Iterable<Text> values,
        Context context
    ) throws IOException, InterruptedException {

        long totalKilled = 0;
        long totalWounded = 0;

        for (Text value : values) {

            String[] fields = value.toString().split("\\t");

            if (fields.length != 2) {
                continue;
            }

            try {
                long killed = Long.parseLong(fields[0]);
                long wounded = Long.parseLong(fields[1]);

                totalKilled += killed;
                totalWounded += wounded;

            } catch (NumberFormatException e) {
                // Skip invalid values.
            }
        }

        result.set(totalKilled + "\t" + totalWounded);

        context.write(key, result);
    }
}

