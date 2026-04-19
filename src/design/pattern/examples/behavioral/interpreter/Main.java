package design.pattern.examples.behavioral.interpreter;
public class Main { public static void main(String[] args){ Expression javaWord=new TerminalExpression("java"); System.out.println(javaWord.interpret("i love java")); }}
interface Expression{ boolean interpret(String context);} class TerminalExpression implements Expression{ private final String token; TerminalExpression(String token){ this.token=token;} public boolean interpret(String context){ return context.contains(token);} }
