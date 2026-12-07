package com.petfood;

public abstract class PetFood {

    private String name;
    private double price;
    private int stock;

    public PetFood(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public abstract String getType();

    public abstract double getDiscountRate();

    public double getFinalPrice() {
        return price - price * getDiscountRate();
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return name + " (" + getType() + ") - Tk " + price + " -> Tk " + getFinalPrice()
                + " (" + (int) (getDiscountRate() * 100) + "% off)  [Stock: " + stock + "]";
    }
}
