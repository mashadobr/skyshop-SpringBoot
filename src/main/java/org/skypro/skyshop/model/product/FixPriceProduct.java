package org.skypro.skyshop.model.product;

import java.util.UUID;

public class FixPriceProduct extends Product {
    private static final double PRICE = 100;

    public FixPriceProduct(String name, UUID id) {
        super(name, id);
    }

    public double getPrice() {
        return PRICE;
    }

    @Override
    public String toString() {
        return getName() + ": " + PRICE;
    }

    @Override
    public boolean IsSpecial() {
        return true;
    }
}
