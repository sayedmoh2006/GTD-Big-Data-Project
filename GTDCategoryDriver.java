import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class GTDCategoryDriver {

    public static void main(String[] args) throws Exception {

        if (args.length != 3) {
            System.err.println(
                "Usage: GTDCategoryDriver <input path> <output path> <field index>"
            );
            System.exit(2);
        }

        Configuration conf = new Configuration();

        int fieldIndex = Integer.parseInt(args[2]);

        if (fieldIndex < 0 || fieldIndex > 3) {
            System.err.println("Field index must be between 0 and 3.");
            System.exit(2);
        }

        conf.setInt("gtd.category.field", fieldIndex);

        Job job = Job.getInstance(
            conf, "GTD Category Incident Analysis"
        );

        job.setJarByClass(GTDCategoryDriver.class);

        job.setMapperClass(GTDCategoryMapper.class);
        job.setReducerClass(GTDCategoryReducer.class);

        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(IntWritable.class);

        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);

        FileInputFormat.addInputPath(
            job, new Path(args[0])
        );

        FileOutputFormat.setOutputPath(
            job, new Path(args[1])
        );

        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
