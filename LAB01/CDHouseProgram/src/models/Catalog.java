/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;
import com.sun.istack.internal.logging.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.logging.Level;

/**
 *
 * @author Duy Pham
 */
public class Catalog extends ArrayList<CD>{
    private final int MAX_SIZE = 10; 
    private final String pathFile = "CDs.dat";
    
    public boolean isMax(){
        return this.size() == MAX_SIZE;
    }
    
    public boolean addCD(CD c){
        if(searchById(c.getId()) != null){
            return false;
        } else {
            this.add(c);
            return true;
        }
    }
    
    public void updateCD(CD c, CD newInformation){
        if(!newInformation.getTitle().equals("")){
            c.setTitle(newInformation.getTitle());
        }
        if(!newInformation.getCollectionName().equals("")){
            c.setCollectionName(newInformation.getCollectionName());
        }
        if(!newInformation.getType().equals("")){
            c.setType(newInformation.getType());
        }
        if(newInformation.getUnitPrice() != -1){
            c.setUnitPrice(newInformation.getUnitPrice());
        }
        if(newInformation.getPublishingYear() != -1){
            c.setPublishingYear(newInformation.getPublishingYear());
        }
    }
    
    public void deleteCD(CD c){
        this.remove(c);
    }
    
    public CD searchById(String id){
        for(CD c : this){
            if(c.getId().equalsIgnoreCase(id)){
                return c;
            }
        }
        return null;
    }
    
    public CD searchByTitle(String title){
        for(CD c: this){
            if(c.getTitle().equalsIgnoreCase(title)){
                return c;
            }
        }
        return null;
    }
    
    public void saveToFile(){
        try{
            FileOutputStream f = new FileOutputStream(pathFile);
            ObjectOutputStream oos = new ObjectOutputStream(f);
            for (CD c : this){
                oos.writeObject(c);
            }
        }catch(IOException ex){
            ex.printStackTrace();
        }     
    }
    
    public void readFromFile(){
        FileInputStream fis = null;
        try{
            File f = new File(pathFile);
            if(!f.exists()){
                System.out.println("CDs.dat not found!");
                return;
            }
            fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            
            while(fis.available() > 0){
                CD c = (CD) ois.readObject();
                this.add(c);
            }
            ois.close();
        }catch(Exception ex){
            ex.printStackTrace();
        } finally {
            try{
                fis.close();
            } catch(IOException ex){
                ex.printStackTrace();
            }
        }
    }
    
}
