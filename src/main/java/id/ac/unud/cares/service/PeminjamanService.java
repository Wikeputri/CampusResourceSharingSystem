/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.service;

import id.ac.unud.cares.model.Peminjaman;
import java.util.ArrayList;

public class PeminjamanService {

    private ArrayList<Peminjaman> daftarPeminjaman;

    public PeminjamanService() {
        daftarPeminjaman = new ArrayList<>();
    }

    public void tambahPeminjaman(Peminjaman peminjaman) {
        daftarPeminjaman.add(peminjaman);
        System.out.println("Peminjaman berhasil ditambahkan.");
    }

    public void lihatPeminjaman() {

        if (daftarPeminjaman.isEmpty()) {
            System.out.println("Belum ada data peminjaman.");
            return;
        }

        System.out.println("======= DATA PEMINJAMAN =======");

        for (Peminjaman peminjaman : daftarPeminjaman) {
            System.out.println(peminjaman);
            System.out.println("------------------------------");
        }
    }

    public Peminjaman cariPeminjaman(String idPeminjaman) {

        for (Peminjaman peminjaman : daftarPeminjaman) {
            if (peminjaman.getIdPeminjaman().equalsIgnoreCase(idPeminjaman)) {
                return peminjaman;
            }
        }

        return null;
    }

    public boolean hapusPeminjaman(String idPeminjaman) {

        Peminjaman peminjaman = cariPeminjaman(idPeminjaman);

        if (peminjaman != null) {
            daftarPeminjaman.remove(peminjaman);
            return true;
        }

        return false;
    }

    public ArrayList<Peminjaman> getDaftarPeminjaman() {
        return daftarPeminjaman;
    }

    public void setDaftarPeminjaman(ArrayList<Peminjaman> daftarPeminjaman) {
        this.daftarPeminjaman = daftarPeminjaman;
    }
}
