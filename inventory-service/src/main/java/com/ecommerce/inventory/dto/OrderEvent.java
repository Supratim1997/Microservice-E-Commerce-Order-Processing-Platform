package com.ecommerce.inventory.dto;

public class OrderEvent {
    private String orderNumber;
    private String productSku;
    private Integer quantity;

    public OrderEvent() {
    }

    public OrderEvent(String orderNumber, String productSku, Integer quantity) {
        this.orderNumber = orderNumber;
        this.productSku = productSku;
        this.quantity = quantity;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }

    public String getProductSku() {
        return productSku;
    }

    public void setProductSku(String productSku) {
        this.productSku = productSku;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
