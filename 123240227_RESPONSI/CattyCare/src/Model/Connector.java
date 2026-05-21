/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Lab Informatika
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class Connector {
    public static Connection;
    private static final String DB_NAME = "cattycare";
    private static final String URL = "jdbc:mysql://localhost:3306/cattycare?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public Connector(){
        try {
            Class.forName("com.mysql.jc.jdbc.Driver");
            connection = DriverManager.getConnection(
            URL,
            USER,
            PASS
            );
            
            System.out.println("koneksi berhasil");
        } catch (Exception e){
            System.out.println("koneksi gagal");
            System.out.println("e.getMessege()");
        }
    }
}
