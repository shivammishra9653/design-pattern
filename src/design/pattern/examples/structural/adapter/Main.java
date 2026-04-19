package design.pattern.examples.structural.adapter;
public class Main { public static void main(String[] args){ PaymentProcessor processor=new LegacyPaymentAdapter(new LegacyGateway()); processor.pay(99.99);} }
interface PaymentProcessor{ void pay(double amount);} class LegacyGateway{ void makePayment(String amount){ System.out.println("Legacy paid: $"+amount);} }
class LegacyPaymentAdapter implements PaymentProcessor{ private final LegacyGateway gateway; LegacyPaymentAdapter(LegacyGateway gateway){ this.gateway=gateway; } public void pay(double amount){ gateway.makePayment(String.format("%.2f",amount)); }}
