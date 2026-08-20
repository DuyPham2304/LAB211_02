/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.ArrayList;
import java.util.Comparator;
import models.Product;
import tools.Acceptable;
import tools.Inputter;

/**
 *
 * @author Duy Pham
 */
public class ProductView extends ArrayList<String>{
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    
    private final String HEADER_TABLE = String.format("-------------------------------------------------------------------------------\n"
            + "| %-5s | %-20s | %-15s | %-10s | %-13s |\n"
            + "-------------------------------------------------------------------------------", "ID", "Name", "Unit Price", "Quantity", "Status");
    
    private final String FOOTER_TABLE ="-------------------------------------------------------------------------------\n";
    
    private Inputter ndl;
    
    public void addItem(String s){
        this.add(s);
    }
    
    public int showMenuAndGetChoice(){
        for(String s : this){
            System.out.println(s);
        }
        return Integer.parseInt(ndl.inputAndLoop("Choice: ", Acceptable.INTEGER_VALID));
    }

    public ProductView() {
        ndl = new Inputter();
    }
    
    public Product getProductInputFromUser(){
        return ndl.enterProductInfo(false);
    }
    
    public Product getNewProductInformation(){
        return ndl.enterProductInfo(true);
    }
    
    public String getProductNameFromUser(){
        return ndl.inputAndLoop("Enter product's name to check existing product: ", Acceptable.STRING_VALID);
    }
    
    public String getProductIdFromUser(String mess){
        return ndl.inputAndLoop(mess, Acceptable.PRODUCT_ID_VALID);
    }
    
    public boolean askUser(){
        String answer = ndl.inputAndLoop("Do you want to go back to main menu?: ", Acceptable.YESNO_VALID).toLowerCase();
        return answer.equalsIgnoreCase("n");
    }
    
    public void displayMessage(String mess){
        System.out.println(ANSI_YELLOW + mess + ANSI_RESET);
        System.out.println("");
    }
    
    public void displayError(String mess){
        System.out.println(ANSI_RED + mess + ANSI_RESET);
        System.out.println("");
    }
    
    public void displayAllProduct(ArrayList<Product> list){
        System.out.println(HEADER_TABLE);
        for(Product p : list){
            System.out.println(p);
        }
        System.out.println(FOOTER_TABLE);
    }
    
    public void displayAllProductWithSort(ArrayList<Product> list){
        list.sort(Comparator.comparingInt(Product::getQuantity).reversed().thenComparingDouble(Product::getUnitPrice));
        displayAllProduct(list);
    }
    
    public void displayProduct(Product p){
        System.out.println("-------------------------");
        System.out.println("ID: " + p.getId());
        System.out.println("Name: " + p.getName());
        System.out.println("Unit price: " + p.getUnitPrice());
        System.out.println("Quantity: " + p.getQuantity());
        System.out.println("Status: " + p.getStatus());
        System.out.println("--------------------------\n");
    }
}
