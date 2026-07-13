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

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UserService userService = new UserService();
        BarangService barangService = new BarangService();
        PeminjamanService peminjamanService = new PeminjamanService();
        
        User userLogin = null;
        
        userService.setDaftarUser(FileManager.loadUser());
        barangService.setDaftarBarang(FileManager.loadBarang());

        int pilihan;
        
            int nomorUser = userService.getJumlahUser() + 1;
            int nomorBarang = barangService.getJumlahBarang() + 1;
            int nomorPeminjaman = 1;
            DateTimeFormatter formatTanggal = DateTimeFormatter.ofPattern("dd-MM-yyyy");
            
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
            System.out.println("8. Kembalikan Barang");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu : ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:

                    System.out.println("\n=== Registrasi User ===");

                    System.out.print("Nama : ");
                    String nama = input.nextLine();

                    System.out.print("Email : ");
                    String email = input.nextLine();
                    if (userService.emailSudahTerdaftar(email)) {
                        System.out.println("Email sudah terdaftar.");
                        break;
                    }
                    
                    String idUser = String.format("U%03d", nomorUser++);
                    System.out.println("ID User : " + idUser);

                    System.out.print("Password : ");
                    String password = input.nextLine();
                    
                    System.out.print("NIM : ");
                    String nim = input.nextLine();

                    System.out.print("Jurusan : ");
                    String jurusan = input.nextLine();

                    System.out.print("Angkatan : ");
                    String angkatan = input.nextLine();
                    
                    System.out.print("No. WhatsApp : ");
                    String noWhatsapp = input.nextLine();

                    Mahasiswa mahasiswa = new Mahasiswa(
                            idUser,
                            nama,
                            email,
                            password,
                            nim,
                            jurusan,
                            angkatan,
                            noWhatsapp
                    );

                    userService.tambahUser(mahasiswa);
                    FileManager.saveUser(userService.getDaftarUser());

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

                    userLogin = userService.login(emailLogin, passwordLogin);

                    if (userLogin != null) {
                        System.out.println("Login berhasil.");
                        System.out.println("Selamat datang, " + userLogin.getNama());
                    } else {
                        System.out.println("Email atau password salah.");
                    }

                    break;

                case 4:
                    if (userLogin == null) {
                        System.out.println("Silakan login terlebih dahulu.");
                        break;
                    }
                    
                    System.out.println("\n=== Tambah Barang ===");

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
                    
                    if (jumlah <= 0) {
                        System.out.println("Jumlah barang harus lebih dari 0.");
                        break;
                    }

                    Barang barangLama = barangService.cariBarang(namaBarang, kategori);

                    if (barangLama != null) {

                        barangLama.setJumlah(barangLama.getJumlah() + jumlah);

                        System.out.println("Barang sudah ada.");
                        System.out.println("Jumlah barang berhasil diperbarui menjadi "
                                + barangLama.getJumlah());

                    } else {
                        String idBarang = String.format("B%03d", nomorBarang++);
                        System.out.println("ID Barang : " + idBarang);

                        String status = "Tersedia";

                        Barang barang = new Barang(
                                idBarang,
                                namaBarang,
                                kategori,
                                jumlah,
                                status,
                                userLogin.getIdUser()
                        );

                        barangService.tambahBarang(barang);
                    }

                    FileManager.saveBarang(barangService.getDaftarBarang());

                    break;

                case 5:
                    barangService.lihatBarang(userService);
                    break;

                case 6:

                    if (userLogin == null) {
                        System.out.println("Silakan login terlebih dahulu.");
                        break;
                    }
                    
                    System.out.println("\n=== Pinjam Barang ===");

                    System.out.println("\n=== Barang yang Tersedia ===");
                    barangService.lihatBarangTersedia(userService);
                    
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
                    
                    if (barangPinjam.getJumlah() == 0) {
                        System.out.println("Maaf, stok barang habis.");
                        break;
                    }
                    
                    if (!barangPinjam.getStatus().equalsIgnoreCase("Tersedia")) {
                        System.out.println("Barang sedang dipinjam dan tidak tersedia.");
                        break;
                    }
                    
                    System.out.print("Tanggal Pinjam (dd-MM-yyyy) : ");
                    String tanggalPinjam = input.nextLine();

                    System.out.print("Tanggal Kembali (dd-MM-yyyy) : ");
                    String tanggalKembali = input.nextLine();

                    try {

                        LocalDate tglPinjam = LocalDate.parse(tanggalPinjam, formatTanggal);
                        LocalDate tglKembali = LocalDate.parse(tanggalKembali, formatTanggal);

                        if (tglKembali.isBefore(tglPinjam)) {
                            System.out.println("Tanggal kembali tidak boleh sebelum tanggal pinjam.");
                            break;
                        }

                    } catch (DateTimeParseException e) {
                        System.out.println("Format tanggal salah. Gunakan format dd-MM-yyyy.");
                        break;
                    }

                    String idPeminjaman = String.format("P%03d", nomorPeminjaman++);
                    System.out.println("ID Peminjaman : " + idPeminjaman);
                    Peminjaman peminjaman = new Peminjaman(
                            idPeminjaman,
                            mahasiswaPinjam,
                            barangPinjam,
                            tanggalPinjam,
                            tanggalKembali,
                            "Dipinjam"
                    );
                    
                    peminjamanService.tambahPeminjaman(peminjaman);

                    // Simpan otomatis ke file
                    FileManager.savePeminjaman(peminjamanService.getDaftarPeminjaman());

                    barangPinjam.setJumlah(barangPinjam.getJumlah() - 1);

                    // Status barang mengikuti jumlah stok
                    if (barangPinjam.getJumlah() > 0) {
                        barangPinjam.setStatus("Tersedia");
                    } else {
                        barangPinjam.setStatus("Dipinjam");
                    }

                    FileManager.saveBarang(barangService.getDaftarBarang());

                    System.out.println("Peminjaman berhasil.");

                    break;

                case 7:
                    if (userLogin == null) {
                        System.out.println("Silakan login terlebih dahulu.");
                        break;
                    }
                    
                    peminjamanService.lihatPeminjaman();
                    break;
                    
                case 8:
                    if (userLogin == null) {
                        System.out.println("Silakan login terlebih dahulu.");
                        break;
                    }

                    System.out.println("\n=== Kembalikan Barang ===");

                    peminjamanService.lihatPeminjaman();

                    System.out.print("ID Peminjaman : ");
                    String idPeminjamanKembali = input.nextLine();

                    Peminjaman dataPeminjaman =
                            peminjamanService.cariPeminjaman(idPeminjamanKembali);

                    if (dataPeminjaman == null) {
                        System.out.println("Data peminjaman tidak ditemukan.");
                        break;
                    }

                    if (dataPeminjaman.getStatus().equalsIgnoreCase("Dikembalikan")) {
                        System.out.println("Barang sudah pernah dikembalikan.");
                        break;
                    }

                    // Ubah status peminjaman
                    dataPeminjaman.setStatus("Dikembalikan");

                    // Ambil barang yang dipinjam
                    Barang barang = dataPeminjaman.getBarang();

                    // Tambah stok
                    barang.setJumlah(barang.getJumlah() + 1);

                    // Status barang mengikuti jumlah
                    if (barang.getJumlah() > 0) {
                        barang.setStatus("Tersedia");
                    } else {
                        barang.setStatus("Dipinjam");
                    }

                    FileManager.saveBarang(barangService.getDaftarBarang());
                    FileManager.savePeminjaman(peminjamanService.getDaftarPeminjaman());

                    System.out.println("Barang berhasil dikembalikan.");

                    break;

                case 0:
                    System.out.println("\nTerima kasih telah menggunakan Campus Resource Sharing System.");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia.");
            }

        } while (pilihan != 0);

        input.close();
    }
}