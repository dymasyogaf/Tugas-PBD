package Tugas2;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    // Menggunakan ArrayList sebagai representasi dari Dynamic Array untuk mengelola
    // menu, dan LinkedHashMap untuk mengelola pesanan (Menu -> Jumlah)
    private static ArrayList<Menu> daftarMenu = new ArrayList<>();
    private static LinkedHashMap<Menu, Integer> daftarPesanan = new LinkedHashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Inisialisasi awal minimal 4 menu makanan dan 4 menu minuman
        inisialisasiMenuAwal();

        boolean berjalan = true;
        while (berjalan) {
            System.out.println("\n==================================");
            System.out.println("   APLIKASI RESTORAN UT MANTAP   ");
            System.out.println("==================================");
            System.out.println("1. Menu Pelanggan (Pemesanan)");
            System.out.println("2. Menu Pemilik (Manajemen Menu)");
            System.out.println("3. Keluar Aplikasi");
            System.out.print("Pilih role Anda (1-3): ");

            String pilihan = scanner.nextLine();
            // Struktur Keputusan Switch-Case untuk Navigasi Utama
            switch (pilihan) {
                case "1":
                    menuPelanggan();
                    break;
                case "2":
                    menuPemilik();
                    break;
                case "3":
                    berjalan = false;
                    System.out.println("Terima kasih telah menggunakan aplikasi ini!");
                    break;
                default:
                    System.out.println("Input tidak valid! Silakan pilih antara 1, 2, atau 3.");
            }
        }
    }

    private static void inisialisasiMenuAwal() {
        // 4 Makanan Awal
        daftarMenu.add(new Menu("Nasi Goreng Spesial", 25000, "Makanan"));
        daftarMenu.add(new Menu("Mie Ayam Jamur", 20000, "Makanan"));
        daftarMenu.add(new Menu("Ayam Bakar Taliwang", 35000, "Makanan"));
        daftarMenu.add(new Menu("Sate Kambing (10 Tusuk)", 45000, "Makanan"));

        // 4 Minuman Awal
        daftarMenu.add(new Menu("Es Teh Manis", 5000, "Minuman"));
        daftarMenu.add(new Menu("Jus Alpukat Kocok", 15000, "Minuman"));
        daftarMenu.add(new Menu("Kopi Susu Gula Aren", 18000, "Minuman"));
        daftarMenu.add(new Menu("Lemon Tea Ice", 8000, "Minuman"));
    }

    // ==================== FITUR PELANGGAN ====================

    private static void menuPelanggan() {
        daftarPesanan.clear(); // Bersihkan pesanan sebelumnya
        boolean memesan = true;

        while (memesan) {
            tampilkanDaftarMenu();
            System.out.println("\nKetik 'selesai' untuk menyudahi pemesanan.");
            System.out.print("Masukkan nama menu yang ingin dipesan: ");
            String inputMenu = scanner.nextLine();

            if (inputMenu.equalsIgnoreCase("selesai")) {
                if (daftarPesanan.isEmpty()) {
                    System.out.println("Anda belum memesan apa pun. Kembali ke menu utama.");
                    return;
                }
                memesan = false;
                break;
            }

            // Validasi pencarian menu dengan Perulangan dan Struktur Keputusan
            Menu menuTerpilih = cariMenuBerdasarkanNama(inputMenu);
            if (menuTerpilih == null) {
                System.out.println("Menu tidak ditemukan! Silakan masukkan nama menu yang sesuai dengan daftar.");
                continue; // Loop kembali meminta input
            }

            // Input jumlah pesanan dengan validasi angka
            int jumlah = 0;
            while (true) {
                System.out.print("Masukkan jumlah pesanan untuk " + menuTerpilih.getNama() + ": ");
                try {
                    jumlah = Integer.parseInt(scanner.nextLine());
                    if (jumlah <= 0) {
                        System.out.println("Jumlah harus lebih dari 0!");
                        continue;
                    }
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Input harus berupa angka murni!");
                }
            }

            // Memasukkan ke dalam array/list pesanan
            tambahAtauUpdatePesanan(menuTerpilih, jumlah);
            System.out.println("Berhasil menambahkan " + jumlah + " " + menuTerpilih.getNama() + " ke keranjang.");
        }

        // Proses hitung dan cetak struk setelah selesai memesan
        hitungDanCetakStruk();
    }

    private static void tampilkanDaftarMenu() {
        System.out.println("\n--- DAFTAR MENU RESTORAN ---");

        System.out.println("[ KATEGORI MAKANAN ]");
        int nomor = 1;
        for (Menu m : daftarMenu) {
            if (m.getKategori().equalsIgnoreCase("Makanan")) {
                System.out.printf("%d. %-25s - Rp %,.0f\n", nomor++, m.getNama(), m.getHarga());
            }
        }

        System.out.println("\n[ KATEGORI MINUMAN ]");
        for (Menu m : daftarMenu) {
            if (m.getKategori().equalsIgnoreCase("Minuman")) {
                System.out.printf("%d. %-25s - Rp %,.0f\n", nomor++, m.getNama(), m.getHarga());
            }
        }
    }

    private static Menu cariMenuBerdasarkanNama(String nama) {
        nama = nama.trim(); // Menghapus spasi di awal/akhir agar pencarian lebih akurat
        for (Menu m : daftarMenu) {
            if (m.getNama().equalsIgnoreCase(nama)) {
                return m;
            }
        }
        return null;
    }

    private static void tambahAtauUpdatePesanan(Menu menu, int jumlah) {
        // LinkedHashMap menyimpan Menu sebagai key, sehingga update jumlah langsung
        daftarPesanan.merge(menu, jumlah, Integer::sum);
    }

    private static void hitungDanCetakStruk() {
        double totalBiayaItem = 0;
        double diskonKelebihan = 0;
        double promoBuy1Get1Potongan = 0;
        String infoPromoMinuman = "";

        System.out.println("\n==================================================");
        System.out.println("                  STRUK PESANAN                   ");
        System.out.println("==================================================");
        System.out.printf("%-25s %-5s %-10s %-10s\n", "Item Menu", "Qty", "Harga", "Total");
        System.out.println("--------------------------------------------------");

        for (Map.Entry<Menu, Integer> entry : daftarPesanan.entrySet()) {
            Menu m = entry.getKey();
            int qty = entry.getValue();
            double totalHargaPerItem = m.getHarga() * qty;
            totalBiayaItem += totalHargaPerItem;
            System.out.printf("%-25s %-5d Rp %-,9.0f Rp %-,10.0f\n",
                    m.getNama(), qty, m.getHarga(), totalHargaPerItem);
        }
        System.out.println("--------------------------------------------------");
        System.out.printf("Subtotal Menu               : Rp %,.0f\n", totalBiayaItem);

        // --- STRUKTUR KEPUTUSAN UNTUK DISKON DAN PROMO ---

        // 1. Promo Buy 1 Get 1 Minuman jika total biaya item > Rp 50.000
        if (totalBiayaItem > 50000) {
            for (Map.Entry<Menu, Integer> entry : daftarPesanan.entrySet()) {
                Menu m = entry.getKey();
                int qty = entry.getValue();
                if (m.getKategori().equalsIgnoreCase("Minuman")) {
                    // Mendapatkan gratis 1 item untuk minuman pertama yang ditemukan di keranjang
                    // jika dibeli > 1
                    if (qty >= 2) {
                        promoBuy1Get1Potongan = m.getHarga();
                        infoPromoMinuman = "Promo Beli 1 Gratis 1 (" + m.getNama() + ")";
                        break;
                    }
                }
            }
        }

        // 2. Diskon 10% jika total biaya item > Rp 100.000
        if (totalBiayaItem > 100000) {
            diskonKelebihan = totalBiayaItem * 0.10;
        }

        double totalSetelahPromo = totalBiayaItem - diskonKelebihan - promoBuy1Get1Potongan;
        double pajak = totalSetelahPromo * 0.10;
        double biayaPelayanan = 20000;
        double totalAkhirkeseluruhan = totalSetelahPromo + pajak + biayaPelayanan;

        // Tampilkan Info Promo jika ada
        if (diskonKelebihan > 0) {
            System.out.printf("Diskon 10%% (>100rb)        : -Rp %,.0f\n", diskonKelebihan);
        }
        if (promoBuy1Get1Potongan > 0) {
            System.out.printf("%-28s: -Rp %,.0f\n", infoPromoMinuman, promoBuy1Get1Potongan);
        }

        System.out.printf("Biaya Pajak (10%%)           : Rp %,.0f\n", pajak);
        System.out.printf("Biaya Pelayanan             : Rp %,.0f\n", biayaPelayanan);
        System.out.println("--------------------------------------------------");
        System.out.printf("TOTAL AKHIR PEMBAYARAN      : Rp %,.0f\n", totalAkhirkeseluruhan);
        System.out.println("==================================================");
    }

    // ==================== FITUR PEMILIK (MANAJEMEN) ====================

    private static void menuPemilik() {
        boolean diMenuPemilik = true;
        while (diMenuPemilik) {
            System.out.println("\n--- MENU PENGELOLAAN PEMILIK ---");
            System.out.println("1. Tambah Menu Baru");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali ke Menu Utama Parent");
            System.out.print("Pilih Aksi (1-4): ");

            String pilihan = scanner.nextLine();
            switch (pilihan) {
                case "1":
                    tambahMenuBaru();
                    break;
                case "2":
                    ubahHargaMenu();
                    break;
                case "3":
                    hapusMenuRestoran();
                    break;
                case "4":
                    diMenuPemilik = false; // Kembali ke parent
                    break;
                default:
                    System.out.println("Pilihan salah! Terus meminta input kembali.");
            }
        }
    }

    private static void tambahMenuBaru() {
        System.out.println("\n--- TAMBAH MENU BARU ---");
        System.out.print("Masukkan Nama Menu Baru: ");
        String nama = scanner.nextLine();

        String kategori = "";
        while (true) {
            System.out.print("Masukkan Kategori (Makanan/Minuman): ");
            kategori = scanner.nextLine();
            if (kategori.equalsIgnoreCase("Makanan") || kategori.equalsIgnoreCase("Minuman")) {
                break;
            }
            System.out.println("Kategori harus 'Makanan' atau 'Minuman'!");
        }

        double harga = 0;
        while (true) {
            System.out.print("Masukkan Harga: ");
            try {
                harga = Double.parseDouble(scanner.nextLine());
                if (harga < 0) {
                    System.out.println("Harga tidak bisa negatif!");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka murni!");
            }
        }

        daftarMenu.add(new Menu(nama, harga, kategori));
        System.out.println("Menu " + nama + " sukses ditambahkan ke daftar restoran.");
    }

    private static void ubahHargaMenu() {
        System.out.println("\n--- UBAH HARGA MENU ---");
        tampilkanMenuDenganNomor();

        int indeks = pilihNomorMenu();
        if (indeks == -1)
            return;

        Menu menuTarget = daftarMenu.get(indeks);
        double hargaBaru = 0;
        while (true) {
            System.out.print("Masukkan Harga Baru untuk " + menuTarget.getNama() + ": ");
            try {
                hargaBaru = Double.parseDouble(scanner.nextLine());
                if (hargaBaru < 0) {
                    System.out.println("Harga tidak bisa negatif!");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka murni!");
            }
        }

        // Konfirmasi perubahan data
        System.out.print("Apakah Anda yakin ingin mengubah harga? (Ya/Tidak): ");
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            menuTarget.setHarga(hargaBaru);
            System.out.println("Harga berhasil diubah!");
        } else {
            System.out.println("Perubahan dibatalkan, tidak ada modifikasi pada data.");
        }
    }

    private static void hapusMenuRestoran() {
        System.out.println("\n--- HAPUS MENU RESTORAN ---");
        tampilkanMenuDenganNomor();

        int indeks = pilihNomorMenu();
        if (indeks == -1)
            return;

        Menu menuTarget = daftarMenu.get(indeks);
        // Konfirmasi penghapusan data
        System.out.print("Apakah Anda yakin ingin menghapus " + menuTarget.getNama() + "? (Ya/Tidak): ");
        String konfirmasi = scanner.nextLine();

        if (konfirmasi.equalsIgnoreCase("Ya")) {
            daftarMenu.remove(indeks);
            System.out.println("Menu berhasil dihapus dari sistem!");
        } else {
            System.out.println("Penghapusan dibatalkan, tidak ada modifikasi pada data.");
        }
    }

    private static void tampilkanMenuDenganNomor() {
        for (int i = 0; i < daftarMenu.size(); i++) {
            Menu m = daftarMenu.get(i);
            System.out.printf("[%d] %-25s (%s) - Rp %,.0f\n", (i + 1), m.getNama(), m.getKategori(), m.getHarga());
        }
    }

    private static int pilihNomorMenu() {
        while (true) {
            System.out.print("Masukkan nomor urut menu: ");
            try {
                int nomor = Integer.parseInt(scanner.nextLine());
                if (nomor >= 1 && nomor <= daftarMenu.size()) {
                    return nomor - 1; // Ubah ke indeks berbasis 0
                }
                System.out.println("Nomor di luar jangkauan pilihan menu yang ada!");
            } catch (NumberFormatException e) {
                System.out.println("Masukkan nomor berupa angka!");
            }
        }
    }
}