package design.pattern.creational.builder;

public class Main {

    public static void main(String args[]) {
        System.out.println("========================== obj1 ");
        Burger burger = new Burger.BurgerBuilder()
                .size("Large")
                .egg(false)
                .mayonese(true)
                .extraCheese(true)
                .onion(true)
                .lattuce(false)
                .build();
        System.out.println(burger.getSize());
    }
}
