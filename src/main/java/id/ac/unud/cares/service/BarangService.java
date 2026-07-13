/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.service;

import id.ac.unud.cares.model.Barang;
import java.util.ArrayList;
import id.ac.unud.cares.model.User;
import id.ac.unud.cares.model.Mahasiswa;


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

    public void lihatBarang(UserService userService) {

        if (daftarBarang.isEmpty()) {
            System.out.println("Belum ada data barang.");
            return;
        }

        System.out.println("========== DAFTAR BARANG ==========");

        for (Barang barang : daftarBarang) {
            User pemilik = userService.cariUser(barang.getIdPemilik());

            System.out.println("ID Barang   : " + barang.getIdBarang());
            System.out.println("Nama Barang : " + barang.getNamaBarang());
            System.out.println("Kategori    : " + barang.getKategori());
            System.out.println("Jumlah      : " + barang.getJumlah());
            System.out.println("Status      : " + barang.getStatus());

            if (pemilik != null) {
                System.out.println("Pemilik     : " + pemilik.getNama());

                if (pemilik instanceof Mahasiswa) {
                    Mahasiswa mahasiswa = (Mahasiswa) pemilik;
                    System.out.println("WhatsApp    : " + mahasiswa.getNoWhatsapp());
                }
            }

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
    
    public void lihatBarangTersedia(UserService userService) {
    boolean ada = false;

    System.out.println("======= BARANG TERSEDIA =======");

    for (Barang barang : daftarBarang) {

        if (barang.getJumlah() > 0) {

            User pemilik = userService.cariUser(barang.getIdPemilik());

            System.out.println("ID Barang   : " + barang.getIdBarang());
            System.out.println("Nama Barang : " + barang.getNamaBarang());
            System.out.println("Kategori    : " + barang.getKategori());
            System.out.println("Jumlah      : " + barang.getJumlah());
            System.out.println("Status      : " + barang.getStatus());

            if (pemilik instanceof Mahasiswa) {
                Mahasiswa mahasiswa = (Mahasiswa) pemilik;
                System.out.println("Pemilik     : " + mahasiswa.getNama());
                System.out.println("WhatsApp    : " + mahasiswa.getNoWhatsapp());
            }

            System.out.println("------------------------------");
            ada = true;
        }
    }

        if (!ada) {
            System.out.println("Tidak ada barang yang tersedia.");
        }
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
    
    public Barang cariBarang(String namaBarang, String kategori) {

        for (Barang barang : daftarBarang) {

            if (barang.getNamaBarang().trim().equalsIgnoreCase(namaBarang.trim())
                    && barang.getKategori().equalsIgnoreCase(kategori)) {

                return barang;
            }
        }

        return null;
    }
}

