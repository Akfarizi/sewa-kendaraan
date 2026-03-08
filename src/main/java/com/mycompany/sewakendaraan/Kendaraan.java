/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sewakendaraan;

/**
 *
 * @author Akfarizi
 */
public abstract class Kendaraan implements InterfaceKendaraan {
    protected String idKendaraan;
    protected boolean tersedia;

    public Kendaraan(String idKendaraan) {
        this.idKendaraan = idKendaraan;
        this.tersedia = true;
    }

    public boolean cekKetersediaan() {
        return tersedia;
    }

    public void aturKetersediaan(boolean status) {
        this.tersedia = status;
    }
}


