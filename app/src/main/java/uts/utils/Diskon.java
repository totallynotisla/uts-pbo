package uts.utils;

import uts.utils.item.Item;

public class Diskon {
    public static double hitungSubtotal(Item[] items) {
        double subtotal = 0;

        for (Item item : items) {
            subtotal += item.getPrice() * item.getQuantity();
        }

        return subtotal;
    }

    public static double hitungDiskon(double subtotal) {
        double discount = 0;

        if (subtotal >= 1e6) {
            discount = 0.04; 
        } else if (subtotal >= 300000) {
            discount = 0.02; 
        } else if (subtotal >= 100000) {
            discount = 0.01; 
        }

        return subtotal * discount;
    }

    public static double hitungPPN(int subtotal) {
        final double PPN_RATE = 0.11;
        return subtotal * PPN_RATE;
    }

    public static double hitungTotal(double subtotal, double diskon, double ppn) {
        return subtotal - diskon + ppn;
    }
}
