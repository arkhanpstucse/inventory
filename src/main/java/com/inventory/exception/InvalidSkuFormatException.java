package com.inventory.exception;

public class InvalidSkuFormatException extends RuntimeException {
    public InvalidSkuFormatException(String message) {
        super(message);
    }

    public InvalidSkuFormatException(String sku, String format) {
        super("Invalid SKU format: " + sku + ". SKU must start with 'SKU-' followed by 8 alphanumeric characters");
    }
}