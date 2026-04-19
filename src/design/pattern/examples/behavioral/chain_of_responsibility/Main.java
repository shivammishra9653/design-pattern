package design.pattern.examples.behavioral.chain_of_responsibility;
public class Main { public static void main(String[] args){ Handler info=new InfoHandler(); Handler error=new ErrorHandler(); info.setNext(error); info.handle("ERROR"); }}
abstract class Handler{ private Handler next; void setNext(Handler next){ this.next=next;} void handle(String level){ if(!process(level) && next!=null) next.handle(level);} abstract boolean process(String level);} 
class InfoHandler extends Handler{ boolean process(String level){ if("INFO".equals(level)){ System.out.println("Handled INFO"); return true;} return false; }}
class ErrorHandler extends Handler{ boolean process(String level){ if("ERROR".equals(level)){ System.out.println("Handled ERROR"); return true;} return false; }}
