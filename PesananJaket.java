/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_manajemen_pesanan_konveksi;

/**
 *
 * @author Kajay PC
 */
public class PesananJaket extends Pesanan {
    private String model;

    public PesananJaket(String id, Integer jumlah, Double harga, String model) {
        super(id, jumlah, harga);
        this.model = model;
    }

    @Override
    public Double hitungTotal() {
        return (jumlah * harga);
    }
}

