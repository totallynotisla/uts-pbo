package uts.utils;

import uts.utils.item.Item;

public class Nota {
    public static String generateNota(Item[] items, double subtotal, double diskon, double total, String metodePembayaran) {
        String res = "=== NOTA BELANJA ===\n";
        res += "Terima kasih telah berbelanja di toko kami!\n";
        res += "Detail Belanja:\n";

        for (Item item : items) {
            res += "- " + item.getName() + " x " + item.getQuantity() + " = " + (item.getPrice() * item.getQuantity()) + "\n";
        }

        res += "Subtotal: " + subtotal + "\n";
        res += "Diskon: " + diskon + "\n";
        res += "Total: " + total + "\n";
        res += "=========================\n";

        res += "Metode Pembayaran: " + metodePembayaran + "\n";

        res += "=========================\n";
        res += "Terima kasih telah berbelanja di toko kami!\n";

        return res;
    }
}
