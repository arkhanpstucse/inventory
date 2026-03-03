package com.inventory.exception;

public class SkuAlreadyExistsException extends RuntimeException {
    // Single constructor
    public SkuAlreadyExistsException(String message) {
        super(message);
    }

    // Factory method for SKU-specific creation
    public static SkuAlreadyExistsException forSku(String sku) {
        return new SkuAlreadyExistsException("Product with SKU '" + sku + "' already exists");
    }
}

// Usage:
// throw SkuAlreadyExistsException.forSku("ABC123");