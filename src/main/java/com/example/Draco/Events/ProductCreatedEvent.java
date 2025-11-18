package com.example.Draco.Events;

import com.example.Draco.Model.Products;

public class ProductCreatedEvent {
    private Products product; // must match JSON structure

    public ProductCreatedEvent() {} // no-args constructor required

    public ProductCreatedEvent(Products product) {
        this.product = product;
    }

    public Products getProduct() { return product; }
    public void setProduct(Products product) { this.product = product; }

    @Override
    public String toString() {
        return "ProductCreatedEvent{" + "product=" + product + '}';
    }
}
