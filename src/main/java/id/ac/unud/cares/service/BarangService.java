/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.service;

import id.ac.unud.cares.model.Barang;
import java.util.ArrayList;

/**
 *
 * @author wike3
 */
public class BarangService {
    private ArrayList<Barang> daftarBarang;

    public BarangService() {
        daftarBarang = new ArrayList<>();
    }

    public void tambahBarang(Barang barang) {
        daftarBarang.add(barang);
        System.out.println("Barang berhasil ditambahkan.");
    }

    public void lihatBarang() {

        if (daftarBarang.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        System.out.println("========== DAFTAR BARANG ==========");

        for (Barang barang : daftarBarang) {
            System.out.println(barang);
            System.out.println("----------------------------------");
        }
    }

    public Barang cariBarang(String idBarang) {

        for (Barang barang : daftarBarang) {
            if (barang.getIdBarang().equalsIgnoreCase(idBarang)) {
                return barang;
            }
        }

        return null;
    }

    public boolean updateBarang(String idBarang,
                                String namaBarang,
                                String kategori,
                                int jumlah,
                                String status) {

        Barang barang = cariBarang(idBarang);

        if (barang != null) {
            barang.setNamaBarang(namaBarang);
            barang.setKategori(kategori);
            barang.setJumlah(jumlah);
            barang.setStatus(status);

            return true;
        }

        return false;
    }

    public boolean hapusBarang(String idBarang) {

        Barang barang = cariBarang(idBarang);

        if (barang != null) {
            daftarBarang.remove(barang);
            return true;
        }

        return false;
    }
    
    public ArrayList<Barang> getDaftarBarang() {
        return daftarBarang;
    }

    public void setDaftarBarang(ArrayList<Barang> daftarBarang) {
        this.daftarBarang = daftarBarang;
    }
    
    public int getJumlahBarang() {
    return daftarBarang.size();
    }
}
    

