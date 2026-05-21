/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author Lab Informatika
 */
import Model.Catty.*;
import View.Catty.ViewCatty;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerCatty {
    ViewCatty view;
    InterfaceDAOCatty daoCatty;
    List<ModelCatty> daftarCatty;
    
public ControllerCatty(ViewCatty view) {
    this.view = view;
    daoCatty = new DAOCatty();
}
public void showAllCatty(){
    daftarCatty = daoCatty.getAll();
    ModelTable table = new ModelTable(daftarCatty);
    view.getTableCatty().setModel(table);
}
public void insertCatty(){
    try {
        ModelCatty catty = new ModelCatty();
        daoCatty.set
    }
}
}
    
