import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class GTDCategoryMapper
        extends Mapper<Object, Text, Text, IntWritable> {

    private final Text category = new Text();
    private final IntWritable one = new IntWritable(1);
    private int fieldIndex;

    @Override
    protected void setup(Context context) {
        fieldIndex = context.getConfiguration()
                .getInt("gtd.category.field", 1);
    }

    @Override
    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString().trim();

        if (line.isEmpty()) {
            return;
        }

        String[] fields = line.split("\\t", -1);

        if (fields.length != 6) {
            return;
        }

        String selectedCategory = fields[fieldIndex].trim();

        if (selectedCategory.isEmpty()) {
            selectedCategory = "Unknown";
        }

        category.set(selectedCategory);
        context.write(category, one);
    }
}