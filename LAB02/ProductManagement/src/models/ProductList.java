/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

/**
 *
 * @author Duy Pham
 */
public class ProductList extends ArrayList<Product>{
    private final String pathFile = "Product.dat";
    
    public int addProduct(Product p){
        if(searchById(p.getId()) != null){
            return -1;
        }
        if(searchByName(p.getName()) != null){
            return -2;
        }else {
            this.add(p);
            return 1;
        }
    }
    
    public boolean updateProduct(Product p, Product newInformation){
        if(!newInformation.getName().equalsIgnoreCase("")){
            if(searchByName(newInformation.getName()) != null){
                return false;
            }
            p.setName(newInformation.getName());
        }
        if(!newInformation.getStatus().equalsIgnoreCase("")){
            p.setStatus(newInformation.getStatus());
        }
        if(newInformation.getUnitPrice() != -1){
            p.setUnitPrice(newInformation.getUnitPrice());
        }
        if(newInformation.getQuantity() != -1){
            p.setQuantity(newInformation.getQuantity());
        }
        return true;
    }
    
    public void deleteProduct(Product p){
        this.remove(p);
    }
    
    
    public Product searchById(String id){
        for(Product p : this){
            if(p.getId().equalsIgnoreCase(id)){
                return p;
            }
        }
        return null;
    }
    
    public Product searchByName(String name){
        for(Product p : this){
            if(p.getName().equalsIgnoreCase(name)){
                return p;
            }
        }
        return null;
    }
    
    public ArrayList<Product> getProductsByName(String name){
        ArrayList<Product> searchedProduct = new ArrayList<>();
        for(Product p : this){
            if(p.getName().toLowerCase().contains(name.toLowerCase())){
                searchedProduct.add(p);
            }
        }
        return searchedProduct;
    }
    
    public boolean saveToFile(){
        try {
            FileOutputStream f = new FileOutputStream(pathFile);
            ObjectOutputStream oos = new ObjectOutputStream(f);
            for (Product c : this) {
                oos.writeObject(c);
            }
            oos.close();
            return true;
        } catch (IOException ex) {
            return false;
        }  
    }
    
    public boolean readFromFile(){
        try{
            File f = new File(pathFile);
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            if(!f.exists()){
                return false;
            }
            while(fis.available() > 0){
                Product p = (Product) ois.readObject();
                this.add(p);
            }
            ois.close();
            return true;
        } catch (IOException | ClassNotFoundException ex){
            return false;
        }
    }
}
