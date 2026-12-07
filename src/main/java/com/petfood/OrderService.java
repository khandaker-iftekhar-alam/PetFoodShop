package com.petfood;

import java.io.IOException;

public class OrderService {

    private FileManager fileManager = new FileManager();

    public double placeOrder(String name, String phone, Cart cart, PetShop shop)
            throws InvalidOrderException, IOException {

        if (name.isEmpty() || phone.isEmpty()) {
            throw new InvalidOrderException("Please enter name and phone number.");
        }
        if (!phone.matches("\\d{11}")) {
            throw new InvalidOrderException("Phone number must be 11 digits.");
        }
        if (cart.isEmpty()) {
            throw new InvalidOrderException("Please add something to the cart.");
        }

        double total = cart.getTotal();
        fileManager.saveOrder(name, phone, cart);

        for (PetFood food : cart.getItems().keySet()) {
            shop.reduceStock(food, cart.getItems().get(food));
        }

        cart.clear();
        return total;
    }
}
