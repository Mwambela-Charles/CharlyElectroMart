
package com.electromart.util;

import com.electromart.model.product.Product;
import com.electromart.model.product.Phone;
import com.electromart.model.product.Laptop;
import com.electromart.model.product.ComputerAccessory;
import com.electromart.model.product.ElectronicComponent;
import com.electromart.model.product.DigitalProduct;
import com.electromart.model.product.SubscriptionProduct;

public class AdminProductFactory {

    public Product createProduct(int choice, InputHelper input) {

        String name = input.readNonEmptyString("Product name: ");
        String description = input.readNonEmptyString("Description: ");
        double price = readPrice(input);

        switch (choice) {

            case 1: {
                int stock = input.readInt("Stock quantity: ");
                double weight = readWeight(input);

                String brand = input.readNonEmptyString("Brand: ");
                String model = input.readNonEmptyString("Model: ");
                String storage = input.readNonEmptyString("Storage capacity: ");

                return new Phone(
                        0, name, description, price,
                        stock, weight, brand, model, storage
                );
            }

            case 2: {
                int stock = input.readInt("Stock quantity: ");
                double weight = readWeight(input);

                String brand = input.readNonEmptyString("Brand: ");
                String processor = input.readNonEmptyString("Processor: ");
                String ram = input.readNonEmptyString("RAM: ");
                String storage = input.readNonEmptyString("Storage capacity: ");

                return new Laptop(
                        0, name, description, price,
                        stock, weight, brand, processor, ram, storage
                );
            }

            case 3: {
                int stock = input.readInt("Stock quantity: ");
                double weight = readWeight(input);

                String brand = input.readNonEmptyString("Brand: ");
                String type = input.readNonEmptyString("Accessory type: ");

                return new ComputerAccessory(
                        0, name, description, price,
                        stock, weight, brand, type
                );
            }

            case 4: {
                int stock = input.readInt("Stock quantity: ");
                double weight = readWeight(input);

                String type = input.readNonEmptyString("Component type: ");
                String specifications =
                        input.readNonEmptyString("Specifications: ");

                return new ElectronicComponent(
                        0, name, description, price,
                        stock, weight, type, specifications
                );
            }

            case 5: {
                String downloadLink =
                        input.readNonEmptyString("Download link: ");

                String licenseKey =
                        input.readNonEmptyString("License key: ");

                return new DigitalProduct(
                        0, name, description, price,
                        downloadLink, licenseKey
                );
            }

            case 6: {
                String period =
                        input.readNonEmptyString("Subscription period: ");

                String serviceDescription =
                        input.readNonEmptyString("Service description: ");

                return new SubscriptionProduct(
                        0, name, description, price,
                        period, serviceDescription
                );
            }

            default:
                throw new IllegalArgumentException(
                        "Invalid product category."
                );
        }
    }

    private double readPrice(InputHelper input) {

        while (true) {
            try {
                double price = Double.parseDouble(
                        input.readNonEmptyString("Price (KES): ")
                );

                if (price >= 0) {
                    return price;
                }

                System.out.println("Price cannot be negative.");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid price.");
            }
        }
    }

    private double readWeight(InputHelper input) {

        while (true) {
            try {
                double weight = Double.parseDouble(
                        input.readNonEmptyString("Weight (kg): ")
                );

                if (weight >= 0) {
                    return weight;
                }

                System.out.println("Weight cannot be negative.");

            } catch (NumberFormatException e) {
                System.out.println("Enter a valid weight.");
            }
        }
    }
}
