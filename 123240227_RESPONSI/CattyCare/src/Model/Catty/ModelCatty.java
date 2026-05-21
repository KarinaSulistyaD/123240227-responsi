/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Catty;

/**
 *
 * @author Lab Informatika
 */
public class ModelCatty {
    
    private int id;
    private String nama_pemilik;
    private String nama_kucing;
    private int nomor_telepon;
    private int lama_penitipan;
    private double biaya;
    
    public int getId(){
        return id;
    }
    public void setId(int id)
    {
        this.id=id;
    }   
    public String getNama_pemilik (){
        return nama_pemilik;
    }
    public void setNama_pemilik(String nama_pemilik)
    {
        this.nama_pemilik=nama_pemilik;
    }
    public String getNama_kucing (){
        return nama_kucing;
    }
    public void setNama_kucing(String nama_kucing)
    {
        this.nama_kucing=nama_kucing;
    }
     public int getNomor_telepon(){
        return nomor_telepon;
    }
    public void setNomor_telepon(int nomor_telepon)
    {
        this.nomor_telepon=nomor_telepon;
    }
    public int getLama_penitipan(){
        return lama_penitipan;
    }
    public void setLama_penitipan(int lama_penitipan){
        this.lama_penitipan=lama_penitipan;
    }
    public double getBiaya(){
        return biaya;
    }
    public void setBiaya(double biaya){
        this.biaya=biaya;
    }
    
}