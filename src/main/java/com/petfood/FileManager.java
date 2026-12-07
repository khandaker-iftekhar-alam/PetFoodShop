package com.petfood;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    private static final String FILE_NAME = "orders.txt";

    public void saveOrder(String name, String phone, Cart cart) throws IOException {
        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write("Customer: " + name + "\n");
            writer.write("Phone: " + phone + "\n");

            for (PetFood food : cart.getItems().keySet()) {
                int quantity = cart.getItems().get(food);
                writer.write(food.getName() + " x " + quantity + " = Tk "
                        + food.getFinalPrice() * quantity
                        + " (" + (int) (food.getDiscountRate() * 100) + "% off)\n");
            }

            writer.write("Total: Tk " + cart.getTotal() + "\n");
            writer.write("----------------------------\n");
        }
    }

    public String readOrders() throws IOException {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return "No orders yet.";
        }

        String text = "";
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                text = text + line + "\n";
            }
        }
        return text;
    }
}
