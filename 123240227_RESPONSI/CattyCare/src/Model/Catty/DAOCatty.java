/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Catty;

/**
 *
 * @author Lab Informatika
 */

import Model.Connector;
import java.sql.*;
import java.util;

public class DAOCatty implements InterfaceDAOCatty{
    final String Insert = "INSERT INTO catty" +
            "(nama_kucing, nama_pemilik, nomor_telepon, lama_pentipan, biaya)" +
            "VALUES (?,?,?,?,?)";
    final Strig update = "UPDATE catty SET" +
            "nama_kucing=?, nama_pemilik=?,"
            + "nomor_telepon=?, lama_penitipan=?, biaya=?"
            + WHERE id=?;
    final String delete = " DELETE FROM penitipan WHERE id=?";
    
    final String select = " SELECT * FROM penitipan";
    
    public DAOCatty(){
        connection = Connector.connection;
    }
    @Override
    public void insert(ModelCatty catty){
        try{
        PreparedStatement = Connection.prepareStatment(insert);
        statment.setString (1, catty.getNama_pemilik());
        statment.setString (2, catty.getNama_kucing());
        statment.setInt (3, catty.getNomor_telepon());
        statment.setInt (4, catty.getLama_penitipan());
        statment.setDouble (5, catty.getBiaya());
        
        Statement.executeUpdate();
        Statement.close();
        }
    }catch (Exception e){
            System.out.println(e.getMessage());
    }    
    public void update(ModelCatty catty){
        try{
        PreparedStatement = Connection.prepareStatment(insert);
        statment.setString (1, catty.getNama_pemilik());
        statment.setString (2, catty.getNama_kucing());
        statment.setInt (3, catty.getNomor_telepon());
        statment.setInt (4, catty.getLama_penitipan());
        statment.setDouble (5, catty.getBiaya());
        Statemen.setInt(8, catty.getId())
        Statement.executeUpdate();
        Statement.close();
        }
    }catch (Exception e){
            System.out.println(e.getMessage());
    }    
}
