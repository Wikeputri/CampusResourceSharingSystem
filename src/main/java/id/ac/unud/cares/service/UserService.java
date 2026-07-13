/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.unud.cares.service;

import id.ac.unud.cares.model.User;
import id.ac.unud.cares.model.Mahasiswa;
import java.util.ArrayList;

public class UserService {

    private ArrayList<User> daftarUser;

    public UserService() {
        daftarUser = new ArrayList<>();
    }

    public void tambahUser(User user) {
        daftarUser.add(user);
        System.out.println("User berhasil ditambahkan.");
    }

    public void tampilkanUser() {
        if (daftarUser.isEmpty()) {
            System.out.println("Belum ada data user.");
        } else {
            for (User user : daftarUser) {
                System.out.println(user);
                System.out.println("----------------------");
            }
        }
    }

    public User cariUser(String idUser) {
        for (User user : daftarUser) {
            if (user.getIdUser().equalsIgnoreCase(idUser)) {
                return user;
            }
        }
        return null;
    }

    public User login(String email, String password) {
        for (User user : daftarUser) {
            if (user.getEmail().equalsIgnoreCase(email)
                    && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
    
    public boolean emailSudahTerdaftar(String email) {
        for (User user : daftarUser) {
            if (user.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }

        return false;
    }
    
    public Mahasiswa cariMahasiswa(String idUser) {

    for (User user : daftarUser) {

        if (user.getIdUser().equalsIgnoreCase(idUser)
                && user instanceof Mahasiswa) {

            return (Mahasiswa) user;
        }
    }

    return null;

    }
    public ArrayList<User> getDaftarUser() {
        return daftarUser;
    }

    public void setDaftarUser(ArrayList<User> daftarUser) {
        this.daftarUser = daftarUser;
    }

    public int getJumlahUser() {
        return daftarUser.size();
    }
}
