/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_manajemen_pesanan_konveksi;

/**
 *
 * @author Kajay PC
 */
public class Pelanggan {
    private String id;
    private String nama;
    private String noHp;

    public Pelanggan(String id, String nama, String noHp) {
        this.id = id;
        this.nama = nama;
        this.noHp = noHp;
    }

    public String getNama() {
        return nama;
    }
}

