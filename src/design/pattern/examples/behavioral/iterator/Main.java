package design.pattern.examples.behavioral.iterator;
import java.util.*;
public class Main { public static void main(String[] args){ NameRepository repo=new NameRepository(); for(String name:repo) System.out.println(name); }}
class NameRepository implements Iterable<String>{ private final String[] names={"Ana","Bob","Cia"}; public Iterator<String> iterator(){ return Arrays.asList(names).iterator(); }}
