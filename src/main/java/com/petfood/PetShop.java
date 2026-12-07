package com.petfood;

import java.util.ArrayList;

public class PetShop {

    private ArrayList<PetFood> foods = new ArrayList<>();

    public PetShop() {
        foods.add(new DogFood("Chicken Kibble 3kg", 2400, 10));
        foods.add(new DogFood("Beef Chunks Can", 320, 20));
        foods.add(new CatFood("Tuna Pouch", 110, 30));
        foods.add(new CatFood("Ocean Fish Kibble", 1350, 8));
    }

    public ArrayList<PetFood> getFoods() {
        return foods;
    }

    public void reduceStock(PetFood food, int quantity) {
        food.setStock(food.getStock() - quantity);
    }
}
