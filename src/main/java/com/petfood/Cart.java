package com.petfood;

import java.util.LinkedHashMap;

public class Cart {

    private LinkedHashMap<PetFood, Integer> items = new LinkedHashMap<>();

    public void addItem(PetFood food, int quantity) throws InvalidOrderException {
        if (quantity <= 0) {
            throw new InvalidOrderException("Quantity must be greater than 0.");
        }

        int newQuantity = items.getOrDefault(food, 0) + quantity;

        if (newQuantity > food.getStock()) {
            throw new InvalidOrderException("Only " + food.getStock() + " left of " + food.getName() + ".");
        }

        items.put(food, newQuantity);
    }

    public double getTotal() {
        double total = 0;
        for (PetFood food : items.keySet()) {
            total = total + food.getFinalPrice() * items.get(food);
        }
        return total;
    }

    public LinkedHashMap<PetFood, Integer> getItems() {
        return items;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}
