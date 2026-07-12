/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.model;

public class Mahasiswa extends User {

    private String nim;
    private String jurusan;
    private String angkatan;

    public Mahasiswa() {
    }

    public Mahasiswa(String idUser, String nama, String email, String password,
                     String nim, String jurusan, String angkatan) {
        super(idUser, nama, email, password);
        this.nim = nim;
        this.jurusan = jurusan;
        this.angkatan = angkatan;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public String getAngkatan() {
        return angkatan;
    }

    public void setAngkatan(String angkatan) {
        this.angkatan = angkatan;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nNIM          : " + nim +
               "\nJurusan      : " + jurusan +
               "\nAngkatan     : " + angkatan;
    }
}
