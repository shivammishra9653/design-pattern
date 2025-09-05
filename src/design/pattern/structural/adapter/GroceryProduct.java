package design.pattern.structural.adapter;

public class GroceryProduct implements GroceryItem {
    @Override
    public String getItemName() {
        return null;
    }

    @Override
    public String getPrice() {
        return null;
    }

    @Override
    public String getStore() {
        return "This is Grocery product from Swiggy Instamart";
    }
}
