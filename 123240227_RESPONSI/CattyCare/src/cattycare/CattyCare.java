/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cattycare;

/**
 *
 * @author Lab Informatika
 */
import Model.Connector;
import View.Catty.ViewCatty;

public class CattyCare {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       new Connector();
       new ViewData().setVisible(true);
    }
    
}
