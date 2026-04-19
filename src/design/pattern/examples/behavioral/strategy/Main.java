package design.pattern.examples.behavioral.strategy;
public class Main { public static void main(String[] args){ PaymentContext context=new PaymentContext(new CardPayment()); context.pay(100); context.setStrategy(new UpiPayment()); context.pay(40); }}
interface PaymentStrategy{ void pay(int amount);} class CardPayment implements PaymentStrategy{ public void pay(int amount){ System.out.println("Card paid: "+amount);} } class UpiPayment implements PaymentStrategy{ public void pay(int amount){ System.out.println("UPI paid: "+amount);} }
class PaymentContext{ private PaymentStrategy strategy; PaymentContext(PaymentStrategy strategy){ this.strategy=strategy;} void setStrategy(PaymentStrategy strategy){ this.strategy=strategy;} void pay(int amount){ strategy.pay(amount);} }
