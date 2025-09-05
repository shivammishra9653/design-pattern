package design.pattern.structural.adapter;

public class Main {

    public static void main(String[] args) {
        SwiggyStore swiggyStore = new SwiggyStore();
        swiggyStore.addItems(new FoodItem());
        swiggyStore.addItems(new FoodItem());

        swiggyStore.addItems(new GroceryItemAdapter(new GroceryProduct()));
        System.out.println(swiggyStore.items.get(0).getRestaurantName());
        System.out.println(swiggyStore.items.get(2).getRestaurantName());
    }
}
