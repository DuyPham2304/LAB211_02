/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.util.ArrayList;
import models.Product;
import models.ProductList;
import view.MenuView;
import view.ProductView;

/**
 *
 * @author Duy Pham
 */
public class ProductController {
    private ProductList productList;
    private ProductView productView;
    private MenuView menuView;

    public ProductController(ProductList productList, ProductView productView, MenuView menuView) {
        this.productList = productList;
        this.productView = productView;
        this.menuView = menuView;
    }
    
    public void start(){
        int choice;
        do{
            choice = menuView.showMenuAndGetChoice();
            
            switch (choice) {
                case 1:
                    handleDisplayAllProduct();
                    break;
                case 2:
                    handleAddProduct();
                    break;
                case 3:
                    handleCheckExistProduct();
                    break;
                case 4:
                    handleSearchProductByName();
                    break;
                case 5:
                    handleUpdateDeleteProduct();
                    break;
                case 6:
                    handleSaveToFile();
                    break;
                case 7:
                    handlePrintAllListFromFile();
                    break;
            }
        }while(choice >= 1 && choice <= 7);
    }
    
    public void handleDisplayAllProduct(){
        if(productList.isEmpty()){
            productView.displayError("There is no product in the system!");
        }else{
            productView.displayAllProduct(productList);
        }
    }
    
    public void handleAddProduct(){
        Product newProduct = productView.getProductInputFromUser();
        
        switch (productList.addProduct(newProduct)) {
            case -1:
                productView.displayError("Unable to add product! Duplicated ID!");
                break;
            case -2:
                productView.displayError("Unable to add product! Duplicated product name!");
                break;
            case 1:
                productView.displayMessage("Add new product successfully!");
                break;
        }
    }
    
    public void handleCheckExistProduct(){
        if(productList.isEmpty()){
            productView.displayError("There is no product in the system to check existence!");
            return;
        }
        
        String productName = productView.getProductNameFromUser();
        if(productList.searchByName(productName) != null){
            productView.displayMessage("Exist Product");
        }else{
            productView.displayError("No Product Found!");
        }
    }
    
    public void handleSearchProductByName(){
        if(productList.isEmpty()){
            productView.displayError("There is no product in the system to search!");
            return;
        }
        
        String productName = productView.getProductNameFromUser();
        ArrayList<Product> searchedProduct = productList.getProductsByName(productName);
        if(searchedProduct.isEmpty()){
            productView.displayError("Have no any Product!");
        }else{
            productView.displayAllProduct(searchedProduct);
        }
    }
    
    public void handleUpdateDeleteProduct(){
        int choice;
        if(productList.isEmpty()){
            productView.displayError("The product list is empty, nothing to update or delete!");
            return;
        }
        do{
            choice = productView.showMenuAndGetChoice();
            if(choice < 1 || choice > 2){
                return;
            }
            switch (choice) {
                case 1:
                    Product updatedProduct = productList.searchById(productView.getProductIdFromUser("Enter product's ID to update: "));
                    if(updatedProduct != null){
                        productView.displayProduct(updatedProduct);
                        Product newInformation = productView.getNewProductInformation();
                        if(productList.updateProduct(updatedProduct, newInformation)){
                            productView.displayMessage("Update product successfully!");
                        }else{
                            productView.displayError("This product's name already existed!");
                        }                     
                    }else{
                        productView.displayError("This product doesn't exist in list!");
                    }
                    break;
                case 2:
                    Product deletedProduct = productList.searchById(productView.getProductIdFromUser("Enter product's ID to delete: "));
                    if(deletedProduct != null){
                        productList.deleteProduct(deletedProduct);
                        productView.displayMessage("Delete product succesfully!");
                    }else{
                        productView.displayError("This product doesn't exist in list!");
                    }
                    break;
            }
        }while(productView.askUser());
    }
    
    public void handleSaveToFile(){
        if(productList.saveToFile()){
            productView.displayMessage("Product list is saved successfully!");
        }else {
            productView.displayError("ERROR: Unable to save Product List to file!");
        }
    }
    
    public void handlePrintAllListFromFile(){
        ProductList loadedList = new ProductList();
        boolean result = loadedList.readFromFile();
        if(result){
            if(loadedList.isEmpty()){
                productView.displayError("There is no product in the system!");
            }else{
                productView.displayAllProductWithSort(loadedList);
            }           
        }else{
            productView.displayError("ERROR: Unable to load Product List from file!");
        }
    }
}
