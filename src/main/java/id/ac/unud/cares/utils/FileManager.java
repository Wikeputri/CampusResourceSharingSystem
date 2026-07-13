/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.utils;

import id.ac.unud.cares.model.Barang;
import id.ac.unud.cares.model.User;
import id.ac.unud.cares.model.Mahasiswa;
import id.ac.unud.cares.model.Peminjaman;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author wike3
 */
public class FileManager {
    private static final String FILE_BARANG = "barang.txt";
    
    private static final String FILE_USER = "user.txt";
    
    private static final String FILE_PEMINJAMAN = "peminjaman.txt";

    public static void saveBarang(ArrayList<Barang> daftarBarang) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_BARANG))) {

            for (Barang barang : daftarBarang) {

                writer.write(
                        barang.getIdBarang() + ";" +
                        barang.getNamaBarang() + ";" +
                        barang.getKategori() + ";" +
                        barang.getJumlah() + ";" +
                        barang.getStatus() + ";" +
                        barang.getIdPemilik()
                );

                writer.newLine();
            }

            System.out.println("Data barang berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data barang.");
            e.printStackTrace();
        }
    }
    
    public static void saveUser(ArrayList<User> daftarUser) {

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_USER))) {

                for (User user : daftarUser) {

                    if (user instanceof Mahasiswa) {

                        Mahasiswa mahasiswa = (Mahasiswa) user;

                        writer.write(
                                mahasiswa.getIdUser() + ";" +
                                mahasiswa.getNama() + ";" +
                                mahasiswa.getEmail() + ";" +
                                mahasiswa.getPassword() + ";" +
                                mahasiswa.getNim() + ";" +
                                mahasiswa.getJurusan() + ";" +
                                mahasiswa.getAngkatan() + ";" +
                                mahasiswa.getNoWhatsapp()
                        );

                        writer.newLine();
                    }
                }

                System.out.println("Data user berhasil disimpan.");

            } catch (IOException e) {
                System.out.println("Gagal menyimpan data user.");
            }
        }
    
    public static void savePeminjaman(ArrayList<Peminjaman> daftarPeminjaman) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PEMINJAMAN))) {

            for (Peminjaman peminjaman : daftarPeminjaman) {

                writer.write(
                        peminjaman.getIdPeminjaman() + ";" +
                        peminjaman.getMahasiswa().getIdUser() + ";" +
                        peminjaman.getBarang().getIdBarang() + ";" +
                        peminjaman.getTanggalPinjam() + ";" +
                        peminjaman.getTanggalKembali() + ";" +
                        peminjaman.getStatus()
                );

                writer.newLine();
            }

            System.out.println("Data peminjaman berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data peminjaman.");
        }
    }

    public static ArrayList<Barang> loadBarang() {

        ArrayList<Barang> daftarBarang = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_BARANG))) {

            String baris;

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(";");

                if (data.length == 6) {

                    Barang barang = new Barang(
                            data[0],                   // idBarang
                            data[1],                   // namaBarang
                            data[2],                   // kategori
                            Integer.parseInt(data[3]), // jumlah
                            data[4],                   // status
                            data[5]                    // idPemilik
                    );

                    daftarBarang.add(barang);
                }
            }

            System.out.println("Data barang berhasil dimuat.");

        } catch (IOException e) {
            System.out.println("File barang belum tersedia atau masih kosong.");
        }

        return daftarBarang;
    }
    
    
    public static ArrayList<User> loadUser() {
        ArrayList<User> daftarUser = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_USER))) {

            String baris;

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(";");

                if (data.length == 8) {

                    Mahasiswa mahasiswa = new Mahasiswa(
                            data[0], // idUser
                            data[1], // nama
                            data[2], // email
                            data[3], // password
                            data[4], // nim
                            data[5], // jurusan
                            data[6], // angkatan
                            data[7]  // No Whatsapp
                    );

                    daftarUser.add(mahasiswa);
                }
            }

            System.out.println("Data user berhasil dimuat.");

        } catch (IOException e) {
            System.out.println("File user belum tersedia atau masih kosong.");
        }

        return daftarUser;
    }

}
