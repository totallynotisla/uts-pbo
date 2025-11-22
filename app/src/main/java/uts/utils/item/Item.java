package uts.utils.item;

public abstract class Item {
    protected String name;
    protected int price;
    private int quantity = 0;

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
