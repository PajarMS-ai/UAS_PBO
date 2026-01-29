/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_manajemen_pesanan_konveksi;

/**
 *
 * @author Kajay PC
 */
import java.io.*;
import java.util.ArrayList;

public class FileManager {
    private static final String FILE = "data_konveksi.txt";

    public static void simpan(String data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE, true))) {
            bw.write(data);
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Gagal simpan file!");
        }
    }

    public static void baca() {
    System.out.println("\n========================================================================================");
    System.out.println("| NO | NAMA     | ID PESANAN | JUMLAH | HARGA       | TOTAL        | STATUS     |");
    System.out.println("========================================================================================");

    try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
        String line;
        int no = 1;

        while ((line = br.readLine()) != null) {
            // Format file: Nama|id,jumlah,harga,total,status
            String[] bagian = line.split("\\|");
            String nama = bagian[0];

            String[] data = bagian[1].split(",");
            String idPesanan = data[0];
            String jumlah = data[1];
            String harga = data[2];
            String total = data[3];
            String status = data[4];

            System.out.printf(
                "| %-2d | %-8s | %-10s | %-6s | %-11s | %-12s | %-10s |\n",
                no++, nama, idPesanan, jumlah, harga, total, status
            );
        }

        System.out.println("========================================================================================");

    } catch (IOException e) {
        System.out.println("File belum ada atau gagal dibaca!");
    }
}


 // 🔥 HAPUS DATA BERDASARKAN ID PESANAN
    public static void hapusData(String idPesanan) {
        ArrayList<String> list = new ArrayList<>();
        boolean ditemukan = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.contains("|" + idPesanan + ",")) {
                    list.add(line);
                } else {
                    ditemukan = true;
                }
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file!");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (String data : list) {
                bw.write(data);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Gagal menulis file!");
            return;
        }

        if (ditemukan) {
            System.out.println("✅ Data dengan ID " + idPesanan + " berhasil dihapus.");
        } else {
            System.out.println("❌ ID Pesanan tidak ditemukan.");
        }
    }
    public static void updateStatusSelesai(String idPesanan) {
    ArrayList<String> list = new ArrayList<>();
    boolean ditemukan = false;

    try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
        String line;

        while ((line = br.readLine()) != null) {
            String[] bagian = line.split("\\|");
            String nama = bagian[0];
            String[] data = bagian[1].split(",");

            if (data[0].equals(idPesanan)) {
                // ambil data lama
                Pesanan pesanan = new PesananKaos(
                        data[0],
                        Integer.parseInt(data[1]),
                        Double.parseDouble(data[2]),
                        "AUTO"
                );

                // 🔥 INI YANG DIMINTA → DIPAKAI DI MAIN
                pesanan.selesaiDiproses();

                list.add(nama + "|" + pesanan.toFile());
                ditemukan = true;
            } else {
                list.add(line);
            }
        }
    } catch (Exception e) {
        System.out.println("Gagal membaca file!");
        return;
    }

    try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
        for (String data : list) {
            bw.write(data);
            bw.newLine();
        }
    } catch (Exception e) {
        System.out.println("Gagal menulis file!");
        return;
    }

    if (ditemukan) {
        System.out.println("✅ Status pesanan berhasil diubah menjadi SELESAI");
    } else {
        System.out.println("❌ ID Pesanan tidak ditemukan");
    }
}
public static String generateIdPesanan() {
    int maxId = 0;

    try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
        String line;

        while ((line = br.readLine()) != null) {
            // Format: Nama|P001,...
            String[] bagian = line.split("\\|");
            String[] data = bagian[1].split(",");
            String id = data[0].substring(1); // ambil angka

            int idAngka = Integer.parseInt(id);
            if (idAngka > maxId) {
                maxId = idAngka;
            }
        }
    } catch (IOException e) {
        // file belum ada → ID mulai dari 1
    }

    return String.format("P%03d", maxId + 1);
}

}

