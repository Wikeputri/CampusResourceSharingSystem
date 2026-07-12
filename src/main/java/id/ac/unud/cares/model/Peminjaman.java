/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.model;

public class Peminjaman {

    private String idPeminjaman;
    private Mahasiswa mahasiswa;
    private Barang barang;
    private String tanggalPinjam;
    private String tanggalKembali;
    private String status;

    public Peminjaman() {
    }

    public Peminjaman(String idPeminjaman,
                      Mahasiswa mahasiswa,
                      Barang barang,
                      String tanggalPinjam,
                      String tanggalKembali,
                      String status) {

        this.idPeminjaman = idPeminjaman;
        this.mahasiswa = mahasiswa;
        this.barang = barang;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalKembali = tanggalKembali;
        this.status = status;
    }

    public String getIdPeminjaman() {
        return idPeminjaman;
    }

    public void setIdPeminjaman(String idPeminjaman) {
        this.idPeminjaman = idPeminjaman;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    public Barang getBarang() {
        return barang;
    }

    public void setBarang(Barang barang) {
        this.barang = barang;
    }

    public String getTanggalPinjam() {
        return tanggalPinjam;
    }

    public void setTanggalPinjam(String tanggalPinjam) {
        this.tanggalPinjam = tanggalPinjam;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID Peminjaman : " + idPeminjaman +
               "\nMahasiswa     : " + mahasiswa.getNama() +
               "\nBarang        : " + barang.getNamaBarang() +
               "\nTanggal Pinjam: " + tanggalPinjam +
               "\nTanggal Kembali: " + tanggalKembali +
               "\nStatus        : " + status;
    }
}
