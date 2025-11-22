
package uts;

import java.util.Scanner;

import uts.utils.Diskon;
import uts.utils.Nota;
import uts.utils.Registrasi;
import uts.utils.item.Buku;
import uts.utils.item.Headphone;
import uts.utils.item.Item;
import uts.utils.item.Penghapus;
import uts.utils.item.Pulpen;

/*
 * Kelas utama untuk menjalankan program
/*
 * Kelas utama untuk menjalankan program
 *
 * Analisa kebutuhan dan identifikasi unsur pengembangan sistem:
 *
 * 1) Class (kelas)
 *    - BB244_240040016 : kelas utama (entry point).
 *    - Registrasi         : bertanggung jawab membuat/menyimpan data customer.
 *    - Diskon             : utilitas untuk perhitungan subtotal, diskon, PPN, total.
 *    - Nota               : utilitas untuk menyusun/menampilkan nota.
 *    - Item (abstrak/interface) : representasi general item yang bisa dibeli.
 *    - Buku, Pulpen, Penghapus, Headphone : implementasi spesifik Item.
 *
 *    Alasan: pemisahan tanggung jawab (SRP) memudahkan pengujian, perluasan, dan
 *    pemeliharaan kode.
 *
 * 2) Object (objek)
 *    - customer (objek Registrasi) : menyimpan nama/email customer.
 *    - scanner (objek Scanner)     : input dari pengguna.
 *    - items[] (array of Item)     : koleksi objek item yang dibeli.
 *    - setiap item (objek Buku/Pulpen/...) : menyimpan nama, harga, kuantitas.
 *
 *    Alasan: objek mewakili entitas domain dan sumber data yang dioperasikan.
 *
 * 3) Interface / Abstract
 *    - Item sebaiknya dibuat sebagai interface atau abstract class:
 *      interface Item {
 *          String getName();
 *          double getPrice();
 *          int getQuantity();
 *          void setQuantity(int q);
 *      }
 *      atau
 *      public abstract class Item { protected final String name; protected final double price; ... }
 *
 *    Alasan: memaksa kontrak yang konsisten untuk semua tipe item dan memudahkan
 *    penambahan item baru tanpa mengubah kode yang memakai Item.
 *
 * 4) Static
 *    - Metode utilitas pada Diskon/Nota dapat bersifat static karena tidak perlu
 *      state instance:
 *      public class Diskon {
 *          public static double hitungSubtotal(Item[] items) { ... }
 *          public static double hitungDiskon(double subtotal) { ... }
 *      }
 *
 *    - Konstanta utilitas juga cocok diletakkan sebagai static (lihat di bagian final).
 *
 *    Alasan: static cocok untuk fungsi/stateless helper yang dipakai global.
 *
 * 5) Final variabel (konstanta)
 *    - Gunakan final untuk konstanta domain yang tidak berubah:
 *      public static final double TAX_RATE = 0.11;
 *
 *    - Di tiap implementasi Item, harga dasar bisa didefinisikan sebagai final:
 *      public class Buku extends Item {
 *          private static final double PRICE = 25000.0;
 *      }
 *
 *
 */
 

public class BB244_240040016 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nama customer: ");
        String customerName = scanner.nextLine();
        System.out.print("Masukkan alamat email customer: ");
        String customerEmail = scanner.nextLine();

        // Registrasi (membuat objek customer)
        Registrasi customer = new Registrasi();
        customer.register(customerName, customerEmail);

        // Input item belanja
        // System.out.print("Masukkan jumlah item yang dibeli: ");
        int itemCount = 6;
        // Item buku = new Buku();
        // Item penghapus = new Penghapus();
        // Item pulpen = new Pulpen();
        // Item headphone = new Headphone();

        System.out.println("MENU ITEM:");
        System.out.println("1. Buku");
        System.out.println("2. Penghapus");
        System.out.println("3. Pulpen");
        System.out.println("4. Headphone");
        System.out.println();

        // scanner.nextLine(); // membersihkan newline

        Item[] items = new Item[itemCount];
        for (int i = 0; i < itemCount; i++) {
            System.out.print("Item " + (i+1) + " - Pilih menu item : ");
            int menu = scanner.nextInt();

            switch (menu) {
                case 1:
                    items[i] = new Buku();
                    break;
                case 2:
                    items[i] = new Penghapus();
                    break;
                case 3:
                    items[i] = new Pulpen();
                    break;
                case 4:
                    items[i] = new Headphone();
                    break;
                default:
                    System.out.println("Item tidak dikenali. Silakan coba lagi.");
                    return;                    
            }

            System.out.print("Masukkan jumlah " + items[i].getName() + " yang dibeli : ");
            int quantity = scanner.nextInt();
            items[i].setQuantity(quantity);
            // scanner.nextLine(); // membersihkan newline

            
        }

        double subtotal = Diskon.hitungSubtotal(items);
        double diskon = Diskon.hitungDiskon(subtotal);
        double ppn = Diskon.hitungPPN((int) subtotal);
        double total = Diskon.hitungTotal(subtotal, diskon, ppn);

        System.out.println("=========================");
        String pmethod = "";
        System.out.println("1. Virtual Account");
        System.out.println("2. Gopay");
        System.out.print("Pilih metode pembayaran:");
        

        int paymentChoice = scanner.nextInt();
        switch (paymentChoice) {
            case 1:
                pmethod = "Virtual Account";
                break;
            case 2:
                pmethod = "Gopay";
                break;
            default:
                System.out.println("Metode pembayaran tidak dikenali.");
                return;                

        }

        String nota = Nota.generateNota(items, subtotal, diskon, total, pmethod);

        System.out.println(nota);
        scanner.close();

        // Proses pembayaran
        
    }
}
