
package com.electromart.model.product;

public class DigitalProduct extends Product {

    private String downloadLink;
    private String licenseKey;

    public DigitalProduct(int productId, String productName,
                          String description, double price,
                          String downloadLink, String licenseKey) {

        super(productId, productName, description, price);

        this.downloadLink = downloadLink;
        this.licenseKey = licenseKey;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    public String getLicenseKey() {
        return licenseKey;
    }

    @Override
    public void displayDetails() {
        System.out.println("Digital Product: " + getProductName());
        System.out.println("Price: KES " + getPrice());
        System.out.println("Download Link: " + downloadLink);
        System.out.println("License Key: " + licenseKey);
    }
}
