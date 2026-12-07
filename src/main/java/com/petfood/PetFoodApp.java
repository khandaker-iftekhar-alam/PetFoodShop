package com.petfood;

import java.io.IOException;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PetFoodApp extends Application {

    private PetShop shop = new PetShop();
    private Cart cart = new Cart();
    private OrderService orderService = new OrderService();
    private FileManager fileManager = new FileManager();

    @Override
    public void start(Stage stage) {

        Label title = new Label("PawBite Pet Food Shop");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        TextField nameField = new TextField();
        nameField.setPromptText("Customer Name");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone Number");

        ComboBox<PetFood> foodBox = new ComboBox<>();
        foodBox.getItems().addAll(shop.getFoods());
        foodBox.setPromptText("Select Pet Food");
        foodBox.setMaxWidth(Double.MAX_VALUE);

        TextField quantityField = new TextField();
        quantityField.setPromptText("Quantity");

        Button addButton = new Button("Add to Cart");
        Button clearButton = new Button("Clear Cart");
        Button placeButton = new Button("Place Order");
        Button historyButton = new Button("View Order History");

        TextArea cartArea = new TextArea();
        cartArea.setEditable(false);

        Label totalLabel = new Label("Total: Tk 0.0");
        totalLabel.setStyle("-fx-font-weight: bold;");

        addButton.setOnAction(e -> {
            try {
                PetFood food = foodBox.getValue();
                if (food == null) {
                    throw new InvalidOrderException("Please select a pet food.");
                }
                int quantity = Integer.parseInt(quantityField.getText());

                cart.addItem(food, quantity);

                cartArea.appendText(food.getName() + " x " + quantity + " = Tk "
                        + food.getFinalPrice() * quantity
                        + " (" + (int) (food.getDiscountRate() * 100) + "% off)\n");
                totalLabel.setText("Total: Tk " + cart.getTotal());
                quantityField.clear();

            } catch (NumberFormatException ex) {
                showError("Quantity must be a number.");
            } catch (InvalidOrderException ex) {
                showError(ex.getMessage());
            }
        });

        clearButton.setOnAction(e -> {
            cart.clear();
            cartArea.clear();
            totalLabel.setText("Total: Tk 0.0");
        });

        placeButton.setOnAction(e -> {
            try {
                double total = orderService.placeOrder(
                        nameField.getText(), phoneField.getText(), cart, shop);

                showMessage("Order placed successfully!\nTotal: Tk " + total
                        + "\nOrder saved to orders.txt");

                nameField.clear();
                phoneField.clear();
                cartArea.clear();
                totalLabel.setText("Total: Tk 0.0");
                foodBox.getItems().setAll(shop.getFoods());   // show updated stock

            } catch (InvalidOrderException ex) {
                showError(ex.getMessage());
            } catch (IOException ex) {
                showError("Could not save the order.");
            }
        });

        historyButton.setOnAction(e -> {
            try {
                TextArea historyArea = new TextArea(fileManager.readOrders());
                historyArea.setEditable(false);

                Stage historyStage = new Stage();
                historyStage.setTitle("Order History");
                historyStage.setScene(new Scene(historyArea, 400, 400));
                historyStage.show();

            } catch (IOException ex) {
                showError("Could not read orders.txt.");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(
                title,
                nameField,
                phoneField,
                foodBox,
                quantityField,
                addButton,
                cartArea,
                totalLabel,
                clearButton,
                placeButton,
                historyButton
        );

        stage.setTitle("PawBite Pet Food Shop");
        stage.setScene(new Scene(root, 450, 600));
        stage.show();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("PawBite");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
