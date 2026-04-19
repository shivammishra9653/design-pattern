package design.pattern.examples.behavioral.visitor;
public class Main { public static void main(String[] args){ Element element=new Book(); element.accept(new PriceVisitor()); }}
interface Element{ void accept(Visitor visitor);} class Book implements Element{ public void accept(Visitor visitor){ visitor.visit(this);} }
interface Visitor{ void visit(Book book);} class PriceVisitor implements Visitor{ public void visit(Book book){ System.out.println("Book price visited"); }}
