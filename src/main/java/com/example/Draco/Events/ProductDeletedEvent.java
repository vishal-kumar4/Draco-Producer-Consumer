package com.example.Draco.Events;


public class ProductDeletedEvent {
    private int productId;

    public ProductDeletedEvent() {}
    public ProductDeletedEvent(int productId) { this.productId = productId; }

    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
}