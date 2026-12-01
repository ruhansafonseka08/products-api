package uk.ac.westminster.products_api.model;

public class DigitalProduct extends Product implements Discountable {

    private String downloadUrl; // new field
    private double fileSize;    // new field
    private double discountedPrice;

    public DigitalProduct() {

    }

    public DigitalProduct(Long id, String name, Double price,
                          String downloadUrl,
                          double fileSize) {
        super(id, name, price);
        this.downloadUrl = downloadUrl;
        this.fileSize = fileSize;
        this.discountedPrice = price;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    @Override
    public String getSummary() {
        return "Digital: Name: " + getName()
                + " | Price: " + getPrice() + " | Url: " + downloadUrl
                + " | File Size: " + fileSize;
    }

    @Override
    public void applyDiscount(double rate) {
        if (rate < 0 || rate > 0.20) {
            throw new IllegalArgumentException("Discount must be between 0 and 20%");
        }
        // no shipping: full rate applies
        discountedPrice = getPrice() * (1 - rate);
    }

    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }
}