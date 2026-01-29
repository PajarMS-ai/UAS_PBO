/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_manajemen_pesanan_konveksi;

/**
 *
 * @author Kajay PC
 */
    public abstract class Pesanan implements StatusPesanan {
    protected String idPesanan;
    protected Integer jumlah;     // Wrapper Class
    protected Double harga;       // Wrapper Class
    protected Status status;

    public Pesanan(String idPesanan, Integer jumlah, Double harga) {
        this.idPesanan = idPesanan;
        this.jumlah = jumlah;
        this.harga = harga;
        this.status = Status.DIPROSES;
        
    }
    

    public abstract Double hitungTotal();

    @Override
    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public Status getStatus() {
        return status;
    }
    // Method untuk menandai pesanan selesai diproses
    public void selesaiDiproses() {
    if (status == Status.DIPROSES) {
        status = Status.SELESAI;
    }
}


    public String toFile() {
        return idPesanan + "," + jumlah + "," + harga + "," + hitungTotal() + "," + status;
    }
}


