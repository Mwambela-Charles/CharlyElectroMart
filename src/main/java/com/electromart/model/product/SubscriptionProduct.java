
package com.electromart.model.product;

public class SubscriptionProduct extends Product {

    private String subscriptionPeriod;
    private String serviceDescription;

    public SubscriptionProduct(int productId, String productName,
                               String description, double price,
                               String subscriptionPeriod,
                               String serviceDescription) {

        super(productId, productName, description, price);

        this.subscriptionPeriod = subscriptionPeriod;
        this.serviceDescription = serviceDescription;
    }

    public String getSubscriptionPeriod() {
        return subscriptionPeriod;
    }

    public String getServiceDescription() {
        return serviceDescription;
    }

    @Override
    public void displayDetails() {
        System.out.println("Subscription: " + getProductName());
        System.out.println("Price: KES " + getPrice());
        System.out.println("Subscription Period: " + subscriptionPeriod);
        System.out.println("Description: " + serviceDescription);
    }
}
/*
*- Inheritance: SubscriptionProduct extends Product.
- Encapsulation: its fields are private.
- Polymorphism: it overrides displayDetails().
- Abstraction: it implements the abstract method inherited from Product.
 */