/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import controllers.ProductController;
import models.ProductList;
import view.MenuView;
import view.ProductView;

/**
 *
 * @author Duy Pham
 */
public class Main {

    public static void main(String[] args) {
        ProductList productList = new ProductList();
        ProductView productView = new ProductView();
        MenuView menuView = new MenuView();

        menuView.addItem("1. Display all products.");
        menuView.addItem("2. Create a Product.");
        menuView.addItem("3. Check exits Product.");
        menuView.addItem("4. Search Product's information by Name.");
        menuView.addItem("5. Update Product.");
        menuView.addItem("6. Save Products to file.");
        menuView.addItem("7. Print list Products from the file.");
        menuView.addItem("Others- Quit.\n");

        productView.addItem("1. Update Product.");
        productView.addItem("2. Delete Product.\n");

        productList.readFromFile();


        ProductController productController = new ProductController(productList, productView, menuView);
        productController.start();
    }
}
