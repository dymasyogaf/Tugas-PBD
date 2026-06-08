package Tugas3;

import java.io.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

// [1]: EXCEPTION HANDLING KUSTOM
class ItemTidakDitemukanException extends Exception {
    public ItemTidakDitemukanException(String message) {
        super(message);
    }
}

// [2]: ABSTRAKSI & ENCAPSULATION
abstract class MenuItem {
    private String nama;
    private double harga;
    private String kategori;

    public MenuItem(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        this.harga = harga;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    // [2A]: ABSTRACT METHOD
    public abstract void tampilMenu();
}

// [3]: INHERITANCE (PEWARISAN)
class Makanan extends MenuItem {
    private String jenisMakanan;

    public Makanan(String nama, double harga, String kategori, String jenisMakanan) {
        super(nama, harga, kategori);
        this.jenisMakanan = jenisMakanan;
    }

    public String getJenisMakanan() {
        return jenisMakanan;
    }

    // [3A]: POLYMORPHISM
    @Override
    public void tampilMenu() {
        System.out.println("[Makanan] " + getNama() + " | Kategori: " + getKategori() + " | Jenis: " + jenisMakanan
                + " | Harga: Rp" + getHarga());
    }
}

class Minuman extends MenuItem {
    private String jenisMinuman;

    public Minuman(String nama, double harga, String kategori, String jenisMinuman) {
        super(nama, harga, kategori);
        this.jenisMinuman = jenisMinuman;
    }

    public String getJenisMinuman() {
        return jenisMinuman;
    }

    @Override
    public void tampilMenu() {
        System.out.println("[Minuman] " + getNama() + " | Kategori: " + getKategori() + " | Jenis: " + jenisMinuman
                + " | Harga: Rp" + getHarga());
    }
}

class Diskon extends MenuItem {
    private double diskonPersen;

    public Diskon(String nama, String kategori, double diskonPersen) {
        super(nama, 0, kategori);
        this.diskonPersen = diskonPersen;
    }

    public double getDiskonPersen() {
        return diskonPersen;
    }

    @Override
    public void tampilMenu() {
        System.out.println(
                "[Diskon] " + getNama() + " | Kategori: " + getKategori() + " | Potongan: " + diskonPersen + "%");
    }
}

// [4]: ARRAYLIST (Koleksi Data)
class Menu {
    private ArrayList<MenuItem> daftarMenu;

    public Menu() {
        daftarMenu = new ArrayList<>();
    }

    public void tambahItem(MenuItem item) {
        daftarMenu.add(item);
        System.out.println("Item berhasil ditambahkan ke menu!");
    }

    public void tampilkanSemuaMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        if (daftarMenu.isEmpty()) {
            System.out.println("Menu masih kosong.");
        } else {
            for (int i = 0; i < daftarMenu.size(); i++) {
                System.out.print((i + 1) + ". ");
                daftarMenu.get(i).tampilMenu();
            }
        }
    }

    // [4A]: EXCEPTION HANDLING (Implementasi)
    public MenuItem getItem(int index) throws ItemTidakDitemukanException {
        if (index < 0 || index >= daftarMenu.size()) {
            throw new ItemTidakDitemukanException("Error: Item dengan nomor tersebut tidak ada di menu!");
        }
        return daftarMenu.get(index);
    }

    // [4B]: FILE I/O (Menyimpan & Memuat Teks)
    public void simpanMenuKeFile(String namaFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile))) {
            for (MenuItem item : daftarMenu) {
                if (item instanceof Makanan) {
                    bw.write("Makanan," + item.getNama() + "," + item.getHarga() + "," + item.getKategori() + ","
                            + ((Makanan) item).getJenisMakanan());
                } else if (item instanceof Minuman) {
                    bw.write("Minuman," + item.getNama() + "," + item.getHarga() + "," + item.getKategori() + ","
                            + ((Minuman) item).getJenisMinuman());
                } else if (item instanceof Diskon) {
                    bw.write("Diskon," + item.getNama() + ",0," + item.getKategori() + ","
                            + ((Diskon) item).getDiskonPersen());
                }
                bw.newLine();
            }
            System.out.println("Data menu berhasil disimpan ke " + namaFile);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan menu: " + e.getMessage());
        }
    }

    public void muatMenuDariFile(String namaFile) {
        daftarMenu.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(namaFile))) {
            String baris;
            while ((baris = br.readLine()) != null) {
                String[] data = baris.split(",");
                if (data[0].equals("Makanan")) {
                    tambahItem(new Makanan(data[1], Double.parseDouble(data[2]), data[3], data[4]));
                } else if (data[0].equals("Minuman")) {
                    tambahItem(new Minuman(data[1], Double.parseDouble(data[2]), data[3], data[4]));
                } else if (data[0].equals("Diskon")) {
                    tambahItem(new Diskon(data[1], data[3], Double.parseDouble(data[4])));
                }
            }
            System.out.println("Data menu berhasil dimuat dari " + namaFile);
        } catch (FileNotFoundException e) {
            System.out.println("File menu tidak ditemukan, membuat menu baru.");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Terjadi kesalahan saat memuat menu: " + e.getMessage());
        }
    }
}

class Pesanan {
    private ArrayList<MenuItem> daftarPesanan;

    public Pesanan() {
        daftarPesanan = new ArrayList<>();
    }

    public void tambahPesanan(MenuItem item) {
        daftarPesanan.add(item);
        System.out.println(item.getNama() + " ditambahkan ke pesanan.");
    }

    public double hitungTotal() {
        double totalHarga = 0;
        double totalDiskonPersen = 0;

        for (MenuItem item : daftarPesanan) {
            if (item instanceof Diskon) {
                totalDiskonPersen += ((Diskon) item).getDiskonPersen();
            } else {
                totalHarga += item.getHarga();
            }
        }

        double potongan = totalHarga * (totalDiskonPersen / 100);
        return totalHarga - potongan;
    }

    public void cetakStruk() {
        System.out.println("\n=== STRUK PESANAN ===");
        for (MenuItem item : daftarPesanan) {
            item.tampilMenu();
        }
        System.out.println("---------------------");
        System.out.println("Total Bayar (setelah diskon): Rp" + hitungTotal());
    }

    public void simpanStrukKeFile(String namaFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(namaFile))) {
            bw.write("=== STRUK PESANAN ===\n");
            for (MenuItem item : daftarPesanan) {
                bw.write("- " + item.getNama() + " : Rp" + item.getHarga() + "\n");
            }
            bw.write("---------------------\n");
            bw.write("Total Bayar (setelah diskon): Rp" + hitungTotal() + "\n");
            System.out.println("Struk berhasil disimpan ke " + namaFile);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menyimpan struk: " + e.getMessage());
        }
    }
}

// [5]: MAIN CLASS & HELPER METHOD
public class ManajemenRestoran {

    private static int bacaInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                if (!scanner.hasNext()) {
                    System.out.println("\nInput tidak tersedia. Program dihentikan.");
                    System.exit(0);
                }
                int nilai = scanner.nextInt();
                scanner.nextLine();
                return nilai;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Masukkan angka.");
                scanner.nextLine();
            }
        }
    }

    private static double bacaDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                if (!scanner.hasNext()) {
                    System.out.println("\nInput tidak tersedia. Program dihentikan.");
                    System.exit(0);
                }
                double nilai = scanner.nextDouble();
                scanner.nextLine();
                return nilai;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Masukkan angka.");
                scanner.nextLine();
            }
        }
    }

    // [6]: EKSEKUSI (RUN) & STRUKTUR KONTROL
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Menu menuRestoran = new Menu();
        Pesanan pesananPelanggan = new Pesanan();
        String fileMenu = "menu.txt";
        String fileStruk = "struk.txt";

        menuRestoran.muatMenuDariFile(fileMenu);

        boolean berjalan = true;

        while (berjalan) {
            System.out.println("\n=== SISTEM MANAJEMEN RESTORAN ===");
            System.out.println("1. Tambah Item Menu");
            System.out.println("2. Tampilkan Menu");
            System.out.println("3. Buat Pesanan");
            System.out.println("4. Cetak & Simpan Struk Pesanan");
            System.out.println("5. Simpan Menu & Keluar");

            int pilihan = bacaInt(scanner, "Pilih menu (1-5): ");

            switch (pilihan) {
                case 1:
                    int tipe = bacaInt(scanner, "Pilih Tipe (1. Makanan, 2. Minuman, 3. Diskon): ");

                    System.out.print("Nama: ");
                    String nama = scanner.nextLine();
                    System.out.print("Kategori (ex: Utama, Dessert, Promo): ");
                    String kategori = scanner.nextLine();

                    if (tipe == 1) {
                        double harga = bacaDouble(scanner, "Harga: ");
                        System.out.print("Jenis Makanan (ex: Pedas, Manis): ");
                        String jenisMak = scanner.nextLine();
                        menuRestoran.tambahItem(new Makanan(nama, harga, kategori, jenisMak));
                    } else if (tipe == 2) {
                        double harga = bacaDouble(scanner, "Harga: ");
                        System.out.print("Jenis Minuman (ex: Dingin, Panas): ");
                        String jenisMin = scanner.nextLine();
                        menuRestoran.tambahItem(new Minuman(nama, harga, kategori, jenisMin));
                    } else if (tipe == 3) {
                        double diskon = bacaDouble(scanner, "Persentase Diskon (ex: 10 untuk 10%): ");
                        menuRestoran.tambahItem(new Diskon(nama, kategori, diskon));
                    } else {
                        System.out.println("Tipe tidak valid!");
                    }
                    break;
                case 2:
                    menuRestoran.tampilkanSemuaMenu();
                    break;
                case 3:
                    menuRestoran.tampilkanSemuaMenu();
                    while (true) {
                        int noMenu = bacaInt(scanner, "Masukkan nomor menu yang ingin dipesan (0 untuk selesai): ");
                        if (noMenu == 0)
                            break;

                        try {
                            MenuItem itemDipesan = menuRestoran.getItem(noMenu - 1);
                            pesananPelanggan.tambahPesanan(itemDipesan);
                        } catch (ItemTidakDitemukanException e) {
                            System.out.println(e.getMessage());
                        }
                    }
                    break;
                case 4:
                    pesananPelanggan.cetakStruk();
                    pesananPelanggan.simpanStrukKeFile(fileStruk);
                    break;
                case 5:
                    menuRestoran.simpanMenuKeFile(fileMenu);
                    System.out.println("Terima kasih telah menggunakan sistem ini!");
                    berjalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
        scanner.close();
    }
}