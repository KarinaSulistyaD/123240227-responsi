/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Model.Catty;

/**
 *
 * @author Lab Informatika
 */
public interface InterfaceDAOCatty {
    public void insert(ModelCatty);
    public void update(ModelCatty);
    public void delete(ModelCatty);
    public void delete(int id);
    public List<ModelCatty> getAll();
    
}
