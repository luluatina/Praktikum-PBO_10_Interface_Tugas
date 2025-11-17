/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum10;

/**
 *
 * @author user
 */
public class Main {
     public static void main(String[] args) {

        // Objek Elektronik
        Pembayaran elektronik = new Elektronik();
        double pajakElektronik = elektronik.hitungPajak(2000000);
        System.out.println("Pajak Elektronik: " + pajakElektronik);

        // Objek Makanan
        Pembayaran makanan = new Makanan();
        double pajakMakanan = makanan.hitungPajak(50000);
        System.out.println("Pajak Makanan: " + pajakMakanan);
    }
}

