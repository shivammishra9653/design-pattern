package design.pattern.creational.builder;


import java.util.Locale;

//Outer class will have getters but not setters.
public class Burger {
    private String size;
    private boolean egg;
    private boolean extraCheese;
    private boolean mayonese;
    private boolean onion;
    private boolean lattuce;

    private Burger(BurgerBuilder burgerBuilder) {
        this.size = burgerBuilder.size;
        this.egg = burgerBuilder.egg;
        this.extraCheese = burgerBuilder.extraCheese;
        this.mayonese = burgerBuilder.mayonese;
        this.onion = burgerBuilder.onion;
        this.lattuce = burgerBuilder.lattuce;

    }

    public String getSize() {
        return size;
    }

    public boolean isEgg() {
        return egg;
    }

    public boolean isExtraCheese() {
        return extraCheese;
    }

    public boolean isMayonese() {
        return mayonese;
    }

    public boolean isOnion() {
        return onion;
    }

    public boolean isLattuce() {
        return lattuce;
    }

    //  This class allowed to have setters but not getters and it will have all the fields of outer class.
    public static  class BurgerBuilder{
    private String size;
    private boolean egg;
    private boolean extraCheese;
    private boolean mayonese;
    private boolean onion;
    private boolean lattuce;

    public BurgerBuilder size(String size){
        System.out.println("Size: " + size);
        this.size = size;
        return this;
    }

    public BurgerBuilder egg(boolean egg) {
        System.out.println("egg: " + egg);

        this.egg  = egg;
        return this;
    }

    public BurgerBuilder extraCheese(boolean extraCheese) {
        System.out.println("extraCheese: " + extraCheese);

        this.extraCheese = extraCheese;
        return this;
    }

    public BurgerBuilder mayonese(boolean mayonese) {
        System.out.println("mayonese: " + mayonese);

        this.mayonese = mayonese;
        return this;
    }
    public BurgerBuilder onion(boolean onion) {
        System.out.println("onion: " + onion);

        this.onion = onion;
        return this;
    }

    public BurgerBuilder lattuce(boolean lattuce) {
        System.out.println("lattuce: " + lattuce);

        this.lattuce = lattuce;
        return this;
    }

    public Burger build(){
        return new Burger(this);
    }
    }

}
