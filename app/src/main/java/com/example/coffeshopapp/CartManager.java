package com.example.coffeshopapp;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static List<CartItem> cartList = new ArrayList<>();

    public static void addItem(Coffee coffee) {
        for (CartItem item : cartList) {
            if (item.getCoffee().getName().equals(coffee.getName())) {
                item.setQuantity(item.getQuantity() + 1);
                return;
            }
        }
        cartList.add(new CartItem(coffee, 1));
    }

    public static void addQuantity(int index) {
        if (index >= 0 && index < cartList.size()) {
            CartItem item = cartList.get(index);
            item.setQuantity(item.getQuantity() + 1);
        }
    }

    public static void removeItem(int index) {
        if (index >= 0 && index < cartList.size()) {
            cartList.remove(index);
        }
    }

    public static List<CartItem> getCart() {
        return cartList;
    }

    public static void clearCart() {
        cartList.clear();
    }

    public static double getTotalPrice() {
        double total = 0;
        for (CartItem item : cartList) {
            total += item.getCoffee().getPrice() * item.getQuantity();
        }
        return total;
    }
}
