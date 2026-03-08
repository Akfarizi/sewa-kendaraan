/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sewakendaraan;

/**
 *
 * @author Akfarizi
 */
import java.util.ArrayList;
import java.util.List;

public class LayananPenyewaan {
    private List<InterfaceKendaraan> kendaraanList = new ArrayList<>();

    public void tambahKendaraan(InterfaceKendaraan kendaraan) {
        kendaraanList.add(kendaraan);
    }

    public void sewaKendaraan(String idKendaraan, int durasiSewa) {
        for (InterfaceKendaraan kendaraan : kendaraanList) {
            if (kendaraan instanceof Kendaraan && ((Kendaraan) kendaraan).idKendaraan.equals(idKendaraan)) {
                if (((Kendaraan) kendaraan).cekKetersediaan()) {
                    kendaraan.sewa();
                    return;
                }
            }
        }
        System.out.println("Kendaraan tidak tersedia.");
    }

    public void kembalikanKendaraan(String idKendaraan) {
        for (InterfaceKendaraan kendaraan : kendaraanList) {
            if (kendaraan instanceof Kendaraan && ((Kendaraan) kendaraan).idKendaraan.equals(idKendaraan)) {
                kendaraan.kembalikan();
                return;
            }
        }
        System.out.println("Kendaraan tidak ditemukan.");
    }
}


