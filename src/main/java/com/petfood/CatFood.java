package com.petfood;

public class CatFood extends PetFood {

    public CatFood(String name, double price, int stock) {
        super(name, price, stock);
    }

    @Override
    public String getType() {
        return "Cat Food";
    }

    @Override
    public double getDiscountRate() {
        return 0.05;
    }
}
