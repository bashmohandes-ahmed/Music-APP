package com.sonora.analytics;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.*;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class TopSongsJob {
 public static class EventMapper extends Mapper<LongWritable,Text,Text,IntWritable> {
  private static final Pattern ID=Pattern.compile("\"songId\"\\s*:\\s*\"([^\"]+)\"");
  public void map(LongWritable key,Text value,Context context)throws IOException,InterruptedException{
   Matcher m=ID.matcher(value.toString());
   if(m.find()) context.write(new Text(m.group(1)),new IntWritable(1));
   else context.getCounter("SONORA","MALFORMED_ROWS").increment(1);
  }
 }
 public static class CountReducer extends Reducer<Text,IntWritable,Text,IntWritable>{
  public void reduce(Text key,Iterable<IntWritable> values,Context context)throws IOException,InterruptedException{
   int sum=0; for(IntWritable v:values)sum+=v.get(); context.write(key,new IntWritable(sum));
  }
 }
 public static void main(String[] args)throws Exception{
  if(args.length!=2)throw new IllegalArgumentException("Usage: TopSongsJob <input> <output>");
  Configuration conf=new Configuration(); Job job=Job.getInstance(conf,"SONORA top songs");
  job.setJarByClass(TopSongsJob.class); job.setMapperClass(EventMapper.class); job.setCombinerClass(CountReducer.class); job.setReducerClass(CountReducer.class);
  job.setOutputKeyClass(Text.class); job.setOutputValueClass(IntWritable.class);
  FileInputFormat.addInputPath(job,new Path(args[0])); FileOutputFormat.setOutputPath(job,new Path(args[1]));
  System.exit(job.waitForCompletion(true)?0:1);
 }
}
