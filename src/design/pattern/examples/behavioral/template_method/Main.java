package design.pattern.examples.behavioral.template_method;
public class Main { public static void main(String[] args){ DataProcessor processor=new CsvProcessor(); processor.process(); }}
abstract class DataProcessor{ final void process(){ read(); transform(); write(); } abstract void read(); abstract void transform(); abstract void write(); } class CsvProcessor extends DataProcessor{ void read(){ System.out.println("Read CSV"); } void transform(){ System.out.println("Transform CSV"); } void write(){ System.out.println("Write CSV"); }}
