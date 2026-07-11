/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.utils;

import id.ac.unud.cares.model.Barang;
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

    public static void saveBarang(ArrayList<Barang> daftarBarang) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_BARANG))) {

            for (Barang barang : daftarBarang) {

                writer.write(
                        barang.getIdBarang() + ";" +
                        barang.getNamaBarang() + ";" +
                        barang.getKategori() + ";" +
                        barang.getJumlah() + ";" +
                        barang.getStatus()
                );

                writer.newLine();
            }

            System.out.println("Data barang berhasil disimpan.");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data barang.");
            e.printStackTrace();
        }
    }

    public static ArrayList<Barang> loadBarang() {

        ArrayList<Barang> daftarBarang = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_BARANG))) {

            String baris;

            while ((baris = reader.readLine()) != null) {

                String[] data = baris.split(";");

                if (data.length == 5) {

                    Barang barang = new Barang(
                            data[0],                   // idBarang
                            data[1],                   // namaBarang
                            data[2],                   // kategori
                            Integer.parseInt(data[3]), // jumlah
                            data[4]                    // status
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

}
    

