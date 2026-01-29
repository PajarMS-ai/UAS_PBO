/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistem_manajemen_pesanan_konveksi;

/**
 *
 * @author Kajay PC
 */
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;

        do {
            System.out.println("\n=== MANAJEMEN PESANAN KONVEKSI ===");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Data");
            System.out.println("3. Hapus Data");
            System.out.println("4. Tandai Pesanan Selesai");
            System.out.println("5. Keluar");
            System.out.print("Pilih : ");
            menu = sc.nextInt();
            sc.nextLine();

            switch (menu) {
                case 1:
                    System.out.print("Nama Pelanggan : ");
                    String nama = sc.nextLine();

                    System.out.print("Jenis (1=Kaos,2=Jaket) : ");
                    int jenis = sc.nextInt();

                    System.out.print("Jumlah : ");
                    Integer jumlah = sc.nextInt();

                    System.out.print("Harga : ");
                    Double harga = sc.nextDouble();
                    sc.nextLine();

                    Pesanan pesanan;
                    if (jenis == 1) {
                        pesanan = new PesananKaos("P001", jumlah, harga, "Cotton");
                    } else {
                        pesanan = new PesananJaket("P002", jumlah, harga, "Hoodie");
                    }

                    FileManager.simpan(nama + "|" + pesanan.toFile());
                    System.out.println("Data berhasil disimpan!");
                    break;

                case 2:
                    FileManager.baca();
                    break;
                
                case 3:
                    System.out.print("Masukkan ID Pesanan yang akan dihapus : ");
                    String idHapus = sc.nextLine();
                    FileManager.hapusData(idHapus);
                    break;
                case 4:
                        
                System.out.print("Masukkan ID Pesanan : ");
                String idUpdate = sc.nextLine();
                FileManager.updateStatusSelesai(idUpdate);
                break;
                case 5:
                    System.out.println("Terima kasih 🙏");
                    break;
            }
            
        } while (menu != 5);
        
    }
}

