/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sewakendaraan;

/**
 *
 * @author Akfarizi
 */public class Motor extends Kendaraan {
    private double tarifHarian;
    private int durasiSewa;

    public Motor(String idKendaraan, double tarifHarian, int durasiSewa) {
        super(idKendaraan);
        this.tarifHarian = tarifHarian;
        this.durasiSewa = durasiSewa;
    }

    @Override
    public void sewa() {
        if (cekKetersediaan()) {
            aturKetersediaan(false);
            System.out.println("Motor " + idKendaraan + " telah disewa.");
        } else {
            System.out.println("Motor " + idKendaraan + " tidak tersedia.");
        }
    }

    @Override
    public void kembalikan() {
        aturKetersediaan(true);
        System.out.println("Motor " + idKendaraan + " telah dikembalikan.");
    }

    @Override
    public double hitungBiayaSewa() {
        return tarifHarian * durasiSewa;
    }
}


