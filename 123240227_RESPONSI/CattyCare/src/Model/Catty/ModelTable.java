/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Catty;

/**
 *
 * @author Lab Informatika
 */
import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTable {
    List<ModelCatty> daftarCatty;
    
    String kolom[]={
        "ID",
        "Nama_kucing",
        "Nama_pemilik",
        "Nomor_telepon",
        "Lama_penitipan",
        "biaya"
    };
    
    public ModelTable(List<ModelCatty>daftaCatty)
    @Override
            public int getRowCount(){
                return daftarCatty.size();
            }
    @Override
            public int getColumnCount(){
                return kolom.length;
            }
    @Override
            public String getColumnName(int column){
                switch (column){
                    case 0:
                        return daftarCatty.get(row).getId();
                    case 1: 
                        return daftarCatty.get(row).getNama_pemilik();
                    case 2:
                        return daftarCatty.get(row).getNama_kucing();
                    case 3:
                        return daftarCatty.get(row).getNomor_telepon();
                    case 4:
                        return daftarCatty.get(row).getLama_peminjaman();
                    case 5:
                        return daftarCatty.get(row).getBiaya();
                        
                        default:
                            return null;
                }
            }
}
