/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

/**
 *
 * @author Lenovo
 */
public class Koneksi {

    public static Connection getKoneksi() {

        Connection conn = null;

        try {

            String url = "jdbc:mysql://localhost:3306/db_waste_cafe";
            String user = "root";
            String pass = "";

            conn = DriverManager.getConnection(url, user, pass);

            System.out.println("Koneksi Berhasil");

        } catch (Exception e) {

            JOptionPane.showMessageDialog(null,
                    "Koneksi Gagal : " + e.getMessage());

        }

        return conn;
    }
}