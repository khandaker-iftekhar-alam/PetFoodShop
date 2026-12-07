# Pet Food Shop

CSE110 (Object Oriented Programming) project — a simple desktop app for a pet food shop, made with **Java** and **JavaFX**.

## Features
- Choose dog food or cat food from a list (shows price, discount and stock)
- Add items to the cart and see the total (Dog food 10% off, Cat food 5% off)
- Clear the cart
- Place an order (saved to `orders.txt`)
- View order history (read from `orders.txt`)

## Classes (10)
- **Data classes:** `PetFood` (abstract), `DogFood`, `CatFood`
- **Non-data classes:** `Main`, `PetFoodApp`, `PetShop`, `Cart`, `OrderService`, `FileManager`, `InvalidOrderException`

## How to run
1. Open the project folder in **Apache NetBeans** (File → Open Project).
2. Press **Run** (F6). Maven downloads JavaFX automatically the first time.

Requires Java 17 or newer.
