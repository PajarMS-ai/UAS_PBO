/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_manajemen_pesanan_konveksi;

/**
 *
 * @author Kajay PC
 */
public class PesananKaos extends Pesanan {
    private String bahan;

    public PesananKaos(String id, Integer jumlah, Double harga, String bahan) {
        super(id, jumlah, harga);
        this.bahan = bahan;
    }

    @Override
    public Double hitungTotal() {
        return (jumlah * harga);
    }
}

