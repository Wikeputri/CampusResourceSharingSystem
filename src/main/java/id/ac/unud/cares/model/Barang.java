/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.model;

/**
 *
 * @author wike3
 */
public class Barang {
    private String idBarang;
    private String namaBarang;
    private String kategori;
    private int jumlah;
    private String status;
    private String idPemilik;

    public Barang() {
    }

    public Barang(String idBarang, String namaBarang, String kategori, int jumlah, String status, String idPemilik) {
        this.idBarang = idBarang;
        this.namaBarang = namaBarang;
        this.kategori = kategori;
        this.jumlah = jumlah;
        this.status = status;
        this.idPemilik = idPemilik;
    }

    public String getIdBarang() {
        return idBarang;
    }

    public void setIdBarang(String idBarang) {
        this.idBarang = idBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public void setNamaBarang(String namaBarang) {
        this.namaBarang = namaBarang;
    }

    public String getKategori() {
        return kategori;
    }

    public void setKategori(String kategori) {
        this.kategori = kategori;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    public String getIdPemilik() {
        return idPemilik;
    }

    public void setIdPemilik(String idPemilik) {
        this.idPemilik = idPemilik;
    }
    

    @Override
    public String toString() {
        return "ID Barang   : " + idBarang +
               "\nNama Barang : " + namaBarang +
               "\nKategori    : " + kategori +
               "\nJumlah      : " + jumlah +
               "\nStatus      : " + status +
               "\nID Pemilik  : " + idPemilik;
    }
    
}
