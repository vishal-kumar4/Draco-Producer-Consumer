package com.example.Draco.Events;

import com.example.Draco.Model.Products;

public class ProductUpdatedEvent {
    private Products product;

    public ProductUpdatedEvent() {}  // no-args constructor
    public ProductUpdatedEvent(Products product) { this.product = product; }

    public Products getProduct() { return product; }
    public void setProduct(Products product) { this.product = product; }
}
