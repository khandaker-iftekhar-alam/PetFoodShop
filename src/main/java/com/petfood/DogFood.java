package com.petfood;

public class DogFood extends PetFood {

    public DogFood(String name, double price, int stock) {
        super(name, price, stock);
    }

    @Override
    public String getType() {
        return "Dog Food";
    }

    @Override
    public double getDiscountRate() {
        return 0.10;
    }
}
