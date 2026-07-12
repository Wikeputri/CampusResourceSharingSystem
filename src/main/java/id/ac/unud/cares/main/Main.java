/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.main;

import id.ac.unud.cares.service.UserService;
import id.ac.unud.cares.service.BarangService;
import id.ac.unud.cares.service.PeminjamanService;
import id.ac.unud.cares.model.User;
import id.ac.unud.cares.model.Barang;
import id.ac.unud.cares.model.Mahasiswa;
import id.ac.unud.cares.model.Peminjaman;
import id.ac.unud.cares.utils.FileManager;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UserService userService = new UserService();
        BarangService barangService = new BarangService();
        PeminjamanService peminjamanService = new PeminjamanService();
        
        barangService.setDaftarBarang(FileManager.loadBarang());

        int pilihan;
        
            int nomorUser = 1;
            int nomorBarang = barangService.getJumlahBarang() + 1;
            int nomorPeminjaman = 1;
            
        do {

            System.out.println("\n=================================");
            System.out.println(" CAMPUS RESOURCE SHARING SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Registrasi Mahasiswa");
            System.out.println("2. Lihat User");
            System.out.println("3. Login");
            System.out.println("4. Tambah Barang");
            System.out.println("5. Lihat Barang");
            System.out.println("6. Pinjam Barang");
            System.out.println("7. Lihat Data Peminjaman");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.println("\n=== Registrasi User ===");

                    String idUser = String.format("U%03d", nomorUser++);
                    System.out.println("ID User : " + idUser);

                    System.out.print("Nama : ");
                    String nama = input.nextLine();

                    System.out.print("Email : ");
                    String email = input.nextLine();

                    System.out.print("Password : ");
                    String password = input.nextLine();
                    
                    System.out.print("NIM : ");
                    String nim = input.nextLine();

                    System.out.print("Jurusan : ");
                    String jurusan = input.nextLine();

                    System.out.print("Angkatan : ");
                    String angkatan = input.nextLine();

                    Mahasiswa mahasiswa = new Mahasiswa(
                            idUser,
                            nama,
                            email,
                            password,
                            nim,
                            jurusan,
                            angkatan
                    );

                    userService.tambahUser(mahasiswa);

                    break;

                case 2:
                    userService.tampilkanUser();
                    break;

                case 3:
                    System.out.println("\n=== Login ===");

                    System.out.print("Email : ");
                    String emailLogin = input.nextLine();

                    System.out.print("Password : ");
                    String passwordLogin = input.nextLine();

                    User loginUser = userService.login(emailLogin, passwordLogin);

                    if (loginUser != null) {
                        System.out.println("Login berhasil.");
                        System.out.println("Selamat datang, " + loginUser.getNama());
                    } else {
                        System.out.println("Email atau password salah.");
                    }

                    break;

                case 4:
                    System.out.println("\n=== Tambah Barang ===");

                    String idBarang = String.format("B%03d", nomorBarang++);
                    System.out.println("ID Barang : " + idBarang);

                    System.out.print("Nama Barang : ");
                    String namaBarang = input.nextLine();

                    System.out.println("Kategori Barang:");
                    System.out.println("1. Elektronik");
                    System.out.println("2. Buku");
                    System.out.println("3. Alat Tulis");
                    System.out.println("4. Olahraga");
                    System.out.println("5. Laboratorium");
                    System.out.println("6. Lainnya");

                    System.out.print("Pilih kategori (1-6): ");
                    int pilihKategori = input.nextInt();
                    input.nextLine();

                    String kategori;

                    switch (pilihKategori) {
                        case 1:
                            kategori = "Elektronik";
                            break;
                        case 2:
                            kategori = "Buku";
                            break;
                        case 3:
                            kategori = "Alat Tulis";
                            break;
                        case 4:
                            kategori = "Olahraga";
                            break;
                        case 5:
                            kategori = "Laboratorium";
                            break;
                        default:
                            kategori = "Lainnya";
                    }

                    System.out.print("Jumlah : ");
                    int jumlah = input.nextInt();
                    input.nextLine();

                    String status = "Tersedia";

                    Barang barang = new Barang(idBarang, namaBarang, kategori, jumlah, status);

                    barangService.tambahBarang(barang);
                    FileManager.saveBarang(barangService.getDaftarBarang());

                    break;

                case 5:
                    barangService.lihatBarang();
                    break;

                case 6:

                    System.out.println("\n=== Pinjam Barang ===");
                    
                    String idPeminjaman = String.format("P%03d", nomorPeminjaman++);
                    System.out.println("ID Peminjaman : " + idPeminjaman);

                    System.out.println("\nDaftar Barang:");
                    barangService.lihatBarang();
                    
                    System.out.print("ID User : ");
                    String idUserPinjam = input.nextLine();

                    Mahasiswa mahasiswaPinjam = userService.cariMahasiswa(idUserPinjam);

                    if (mahasiswaPinjam == null) {
                        System.out.println("Mahasiswa tidak ditemukan.");
                        break;
                    }

                    System.out.print("ID Barang : ");
                    String idBarangPinjam = input.nextLine();

                    Barang barangPinjam = barangService.cariBarang(idBarangPinjam);

                    if (barangPinjam == null) {
                        System.out.println("Barang tidak ditemukan.");
                        break;
                    }
                    
                    if (!barangPinjam.getStatus().equalsIgnoreCase("Tersedia")) {
                        System.out.println("Barang sedang dipinjam dan tidak tersedia.");
                        break;
                    }
                    
                    System.out.print("Tanggal Pinjam : ");
                    String tanggalPinjam = input.nextLine();

                    System.out.print("Tanggal Kembali : ");
                    String tanggalKembali = input.nextLine();

                    Peminjaman peminjaman = new Peminjaman(
                            idPeminjaman,
                            mahasiswaPinjam,
                            barangPinjam,
                            tanggalPinjam,
                            tanggalKembali,
                            "Dipinjam"
                    );

                    peminjamanService.tambahPeminjaman(peminjaman);
                    
                    barangPinjam.setStatus("Dipinjam");
                    
                    FileManager.saveBarang(barangService.getDaftarBarang());
                   
                    System.out.println("Status barang berubah menjadi Dipinjam.");

                    break;

                case 7:
                    peminjamanService.lihatPeminjaman();
                    break;

                case 0:
                    System.out.println("Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}