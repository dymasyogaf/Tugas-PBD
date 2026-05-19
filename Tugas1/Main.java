package Tugas1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Inisialisasi Array Menu (Minimal 4 menu per kategori)[cite: 1]
        Menu[] daftarMenu = new Menu[8];

        // Makanan
        daftarMenu[0] = new Menu("Nasi Padang", 25000, "Makanan");
        daftarMenu[1] = new Menu("Nasi Uduk", 15000, "Makanan");
        daftarMenu[2] = new Menu("Ayam Bakar", 30000, "Makanan");
        daftarMenu[3] = new Menu("Sate Ayam", 20000, "Makanan");

        // Minuman
        daftarMenu[4] = new Menu("Es Teh", 5000, "Minuman");
        daftarMenu[5] = new Menu("Jus Jeruk", 10000, "Minuman");
        daftarMenu[6] = new Menu("Kopi Hitam", 12000, "Minuman");
        daftarMenu[7] = new Menu("Air Mineral", 4000, "Minuman");

        // Menampilkan Pesan Sambutan dan Menu (Tanpa Looping)[cite: 1]
        System.out.println("Selamat Datang di Restoran!");
        System.out.println("========== DAFTAR MENU ==========");
        System.out.println("[ MAKANAN ]");
        System.out.println("1. " + daftarMenu[0].nama + " \t: Rp " + daftarMenu[0].harga);
        System.out.println("2. " + daftarMenu[1].nama + " \t: Rp " + daftarMenu[1].harga);
        System.out.println("3. " + daftarMenu[2].nama + " \t: Rp " + daftarMenu[2].harga);
        System.out.println("4. " + daftarMenu[3].nama + " \t: Rp " + daftarMenu[3].harga);

        System.out.println("\n[ MINUMAN ]");
        System.out.println("5. " + daftarMenu[4].nama + " \t: Rp " + daftarMenu[4].harga);
        System.out.println("6. " + daftarMenu[5].nama + " \t: Rp " + daftarMenu[5].harga);
        System.out.println("7. " + daftarMenu[6].nama + " \t: Rp " + daftarMenu[6].harga);
        System.out.println("8. " + daftarMenu[7].nama + " \t: Rp " + daftarMenu[7].harga);
        System.out.println("=================================\n");

        // 2. Pemesanan (Maksimal 4 pesanan)[cite: 1]
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan pesanan (Format: Nama Menu = Jumlah)");
        System.out.println("Jika pesanan kurang dari 4, kosongkan saja lalu tekan Enter.\n");

        System.out.print("Pesanan 1: ");
        String p1 = input.nextLine();
        System.out.print("Pesanan 2: ");
        String p2 = input.nextLine();
        System.out.print("Pesanan 3: ");
        String p3 = input.nextLine();
        System.out.print("Pesanan 4: ");
        String p4 = input.nextLine();

        // 3. Menghitung Total Biaya dengan memanggil method[cite: 1]
        double total1 = hitungHargaItem(p1, daftarMenu);
        double total2 = hitungHargaItem(p2, daftarMenu);
        double total3 = hitungHargaItem(p3, daftarMenu);
        double total4 = hitungHargaItem(p4, daftarMenu);

        double totalBiayaKeseluruhan = total1 + total2 + total3 + total4;

        // 4. Struktur Keputusan untuk Diskon dan Promo[cite: 1]
        double diskon = 0;
        String infoPromo = "-";

        // Diskon 10% jika > Rp 100.000[cite: 1]
        if (totalBiayaKeseluruhan > 100000) {
            diskon = totalBiayaKeseluruhan * 0.10;
        }

        // Beli 1 Gratis 1 Minuman jika > Rp 50.000[cite: 1]
        if (totalBiayaKeseluruhan > 50000) {
            infoPromo = "Aktif (Beli 1 Gratis 1 Minuman)";
        }

        // Hitung Pajak (10%) dan Biaya Pelayanan (Rp 20.000)[cite: 1]
        double pajak = totalBiayaKeseluruhan * 0.10;
        double biayaPelayanan = 20000;

        // Total Akhir[cite: 1]
        double totalBayarAkhir = (totalBiayaKeseluruhan - diskon) + pajak + biayaPelayanan;

        // 5. Mencetak Struk Pesanan[cite: 1]
        System.out.println("\n================ STRUK PESANAN ================");
        System.out.println("Rincian Item:");
        cetakDetailItem(p1, daftarMenu);
        cetakDetailItem(p2, daftarMenu);
        cetakDetailItem(p3, daftarMenu);
        cetakDetailItem(p4, daftarMenu);

        System.out.println("-----------------------------------------------");
        System.out.println("Total Harga Awal  : Rp " + totalBiayaKeseluruhan);
        System.out.println("Diskon (10%)      : Rp " + diskon);
        System.out.println("Pajak (10%)       : Rp " + pajak);
        System.out.println("Biaya Pelayanan   : Rp " + biayaPelayanan);
        System.out.println("Promo Penawaran   : " + infoPromo);
        System.out.println("-----------------------------------------------");
        System.out.println("TOTAL BAYAR       : Rp " + totalBayarAkhir);
        System.out.println("===============================================");

        input.close();
    }

    // Method untuk Menghitung Harga 1 Baris Pesanan (Mengolah String & Array)[cite:
    // 1]
    public static double hitungHargaItem(String pesanan, Menu[] daftar) {
        if (pesanan.isEmpty() || !pesanan.contains("="))
            return 0;

        String[] bagian = pesanan.split("=");
        String nama = bagian[0].trim();
        int jumlah = Integer.parseInt(bagian[1].trim());

        // Pencarian harga manual tanpa loop[cite: 1]
        if (nama.equalsIgnoreCase(daftar[0].nama))
            return daftar[0].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[1].nama))
            return daftar[1].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[2].nama))
            return daftar[2].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[3].nama))
            return daftar[3].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[4].nama))
            return daftar[4].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[5].nama))
            return daftar[5].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[6].nama))
            return daftar[6].harga * jumlah;
        else if (nama.equalsIgnoreCase(daftar[7].nama))
            return daftar[7].harga * jumlah;

        return 0;
    }

    // Method untuk Mencetak Detail Item ke Struk (Tanpa Loop)[cite: 1]
    public static void cetakDetailItem(String pesanan, Menu[] daftar) {
        if (pesanan.isEmpty() || !pesanan.contains("="))
            return;

        String[] bagian = pesanan.split("=");
        String nama = bagian[0].trim();
        int jumlah = Integer.parseInt(bagian[1].trim());
        double hargaSatuan = 0;

        // Pencarian harga satuan manual tanpa loop[cite: 1]
        if (nama.equalsIgnoreCase(daftar[0].nama))
            hargaSatuan = daftar[0].harga;
        else if (nama.equalsIgnoreCase(daftar[1].nama))
            hargaSatuan = daftar[1].harga;
        else if (nama.equalsIgnoreCase(daftar[2].nama))
            hargaSatuan = daftar[2].harga;
        else if (nama.equalsIgnoreCase(daftar[3].nama))
            hargaSatuan = daftar[3].harga;
        else if (nama.equalsIgnoreCase(daftar[4].nama))
            hargaSatuan = daftar[4].harga;
        else if (nama.equalsIgnoreCase(daftar[5].nama))
            hargaSatuan = daftar[5].harga;
        else if (nama.equalsIgnoreCase(daftar[6].nama))
            hargaSatuan = daftar[6].harga;
        else if (nama.equalsIgnoreCase(daftar[7].nama))
            hargaSatuan = daftar[7].harga;

        double total = hargaSatuan * jumlah;
        System.out.println("- " + nama + " (" + jumlah + "x) @ Rp " + hargaSatuan + " = Rp " + total);
    }
}