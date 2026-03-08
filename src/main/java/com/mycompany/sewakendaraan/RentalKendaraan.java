/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sewakendaraan;

/**
 *
 * @author Akfarizi
 */
public class RentalKendaraan {
    public static void main(String[] args) {
        LayananPenyewaan layananPenyewaan = new LayananPenyewaan();

        InterfaceKendaraan mobil = new Mobil("PAJERO", 100, 3);  
        InterfaceKendaraan motor = new Motor("NINJA", 30, 2);  
        InterfaceKendaraan truk = new Truk("COLT", 200, 5, 1.5, 100);  

        layananPenyewaan.tambahKendaraan(mobil);
        layananPenyewaan.tambahKendaraan(motor);
        layananPenyewaan.tambahKendaraan(truk);

        layananPenyewaan.sewaKendaraan("PAJERO", 3);
        layananPenyewaan.sewaKendaraan("NINJA", 2);
        layananPenyewaan.sewaKendaraan("COLT", 5);

        layananPenyewaan.kembalikanKendaraan("PAJERO");
        layananPenyewaan.kembalikanKendaraan("VESPA ");
        layananPenyewaan.kembalikanKendaraan("COLT");
    }
}


