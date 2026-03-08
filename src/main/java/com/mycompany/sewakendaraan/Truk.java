/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sewakendaraan;

/**
 *
 * @author Akfarizi
 */
public class Truk extends Kendaraan {
    private double tarifHarian;
    private int durasiSewa;
    private double biayaTambahanPerKm;
    private double jarakTempuh;

    public Truk(String idKendaraan, double tarifHarian, int durasiSewa,
            double biayaTambahanPerKm, double jarakTempuh) {
        super(idKendaraan);
        this.tarifHarian = tarifHarian;
        this.durasiSewa = durasiSewa;
        this.biayaTambahanPerKm = biayaTambahanPerKm;
        this.jarakTempuh = jarakTempuh;
    }

    @Override
    public void sewa() {
        if (cekKetersediaan()) {
            aturKetersediaan(false);
            System.out.println("Truk " + idKendaraan + " telah disewa.");
        } else {
            System.out.println("Truk " + idKendaraan + " tidak tersedia.");
        }
    }

    @Override
    public void kembalikan() {
        aturKetersediaan(true);
        System.out.println("Truk " + idKendaraan + " telah dikembalikan.");
    }

    @Override
    public double hitungBiayaSewa() {
        double biayaSewa = tarifHarian * durasiSewa;
        double biayaTambahan = biayaTambahanPerKm * jarakTempuh;
        return biayaSewa + biayaTambahan;
    }
}

