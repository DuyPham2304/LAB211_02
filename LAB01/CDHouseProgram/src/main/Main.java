/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import controllers.CDController;
import models.Catalog;
import view.CDView;
import view.MenuView;

/**
 *
 * @author Duy Pham
 */
public class Main {
    public static void main(String[] args) {
        Catalog catalog = new Catalog();
        CDView cdView = new CDView();
        MenuView menuView = new MenuView();
        
        menuView.addItem("1. Add CD to the catalog");
        menuView.addItem("2. Search CD by CD title");
        menuView.addItem("3. Display the catalog");
        menuView.addItem("4. Update CD");
        menuView.addItem("5. Save account to file");
        menuView.addItem("6. Print list CDs from file");
        
        cdView.addItem("1. Update CD");
        cdView.addItem("2. Delete CD");
        
        catalog.readFromFile();
        
        CDController cdController = new CDController(catalog, cdView, menuView);
        cdController.start();
    }
}
