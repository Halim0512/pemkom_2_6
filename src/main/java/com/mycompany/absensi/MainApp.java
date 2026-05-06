package com.mycompany.absensi;

import com.mycompany.absensi.dao.UserDAO;
import com.mycompany.absensi.dao.LogDAO;

import java.time.LocalDateTime;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM ABSENSI RFID ===");
        System.out.print("Scan RFID: ");
        String uid = input.nextLine();

        UserDAO userDAO = new UserDAO();

        // =====================
        // CEK USER
        // =====================
        if (!userDAO.isUserExist(uid)) {
            System.out.println("User belum terdaftar!");

            System.out.print("Masukkan Nama: ");
            String nama = input.nextLine();

            System.out.print("Masukkan NIM: ");
            String nim = input.nextLine();

            System.out.print("Masukkan Program Studi: ");
            String prodi = input.nextLine();

            // 🔥 TAMBAHAN INPUT LOGIN
            System.out.print("Buat Username: ");
            String username = input.nextLine();

            System.out.print("Buat Password: ");
            String password = input.nextLine();

            System.out.print("Role (admin/mahasiswa): ");
            String role = input.nextLine();

            // =====================
            // BUAT USER BARU
            // =====================
            User newUser = new User();
            newUser.setUidRfid(uid);
            newUser.setNamaLengkap(nama);
            newUser.setNim(nim);
            newUser.setProgramStudi(prodi);
            newUser.setUsername(username);
            newUser.setPassword(password);
            newUser.setRole(role);

            userDAO.insertUser(newUser);

            System.out.println("User berhasil didaftarkan!");
        }

        // =====================
        // PROSES ABSENSI
        // =====================
        LogDAO logDAO = new LogDAO();

        LogAbsensi log = new LogAbsensi();
        log.setUidRfid(uid);
        log.setWaktuTap(LocalDateTime.now());

        String lastStatus = logDAO.getLastStatus(uid);

        if (lastStatus == null || lastStatus.equals("KELUAR")) {
            log.setStatus("MASUK");
        } else {
            log.setStatus("KELUAR");
        }

        logDAO.insertLog(log);

        System.out.println("Absensi berhasil: " + log.getStatus());
    }
}