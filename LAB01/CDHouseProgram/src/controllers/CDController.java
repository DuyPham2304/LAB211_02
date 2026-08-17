/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import models.CD;
import models.Catalog;
import view.CDView;
import view.MenuView;

/**
 *
 * @author Duy Pham
 */
public class CDController {

    private Catalog catalog;
    private CDView cdView;
    private MenuView menuView;

    public CDController(Catalog catalog, CDView cdView, MenuView menuView) {
        this.catalog = catalog;
        this.cdView = cdView;
        this.menuView = menuView;
    }

    public void start() {
        int choice;
        do {
            choice = menuView.showMenuAndGetChoice();

            switch (choice) {
                case 1:
                    handleAddCD();
                    break;
                case 2:
                    handleSearchCD();
                    break;
                case 3:
                    handleDisplayAllCD();
                    break;
                case 4:
                    handleUpdateDeleteCD();
                    break;
                case 5:
                    handleSaveToFile();
                    if(cdView.askUserYN().equals("n")){
                        return;
                    }
                    break;
                case 6:
                    handleReadFromFile();
                    break;
            }
        } while (choice >= 1 && choice <= 6);
    }

    public void handleAddCD() {
        if (!catalog.isMax()) {
            CD newCD = cdView.getCDInputFromUser();

            if (catalog.addCD(newCD)) {
                cdView.displayMessage("Add new CD successfully!");
            } else {
                cdView.displayMessage("Failed to add CD. Duplicate ID.");
            }
        } else {
            cdView.displayMessage("catalog is full!");
        }
    }
    
    public void handleSearchCD(){
        if(catalog.isEmpty()){
            cdView.displayMessage("There are no CDs in the catalog!");
            return;
        }
        String inputTitle = cdView.getCDTitleFromUser();
        CD searchedCD = catalog.searchByTitle(inputTitle);       
        if(searchedCD != null){
            cdView.displayCD(searchedCD);
        } else {
            cdView.displayMessage("There is no CD with searched title!");
        }
    }
    
    public void handleDisplayAllCD(){
        if(catalog.isEmpty()){
            cdView.displayMessage("There are no CDs in the catalog!");
        } else {
            cdView.displayAllCDSortByID(catalog);
        }       
    }
    
    public void handleUpdateDeleteCD(){
        int choice;
        boolean exit = true;
        if(catalog.isEmpty()){
            cdView.displayMessage("There are no CDs in catalog to update or delete!");
            return;
        }
        do {
            choice = cdView.showMenuAndGetChoice();
            switch (choice) {
                case 1:
                    CD updatedCD = catalog.searchById(cdView.getCDIdFromUser("Enter CD ID to update: "));
                    if(updatedCD != null){
                        cdView.displayCD(updatedCD);
                        CD newInformation = cdView.getNewCDInformation();
                        catalog.updateCD(updatedCD, newInformation);
                        cdView.displayMessage("Update CD successfully!");
                    } else {
                        cdView.displayMessage("This CD ID doesn't exit in the catalog!");
                    }
                    break;
                case 2:
                    CD deletedCD = catalog.searchById(cdView.getCDIdFromUser("Enter CD ID to delete: "));
                    if(deletedCD != null){
                        catalog.deleteCD(deletedCD);
                        cdView.displayMessage("Delete CD succesfully!");
                    }else{
                        cdView.displayMessage("This CD ID doesn't exit in the catalog!");
                    }
                    break;
                default:
                    return;
            }
            if(cdView.askUserYN().equals("n")){
                exit = false;
            }
        }while(exit);
    }
    
    public void handleSaveToFile(){
        if(catalog.saveToFile()){
            cdView.displayMessage("Catalog is saved succesfully!");
        } else {
            cdView.displayMessage("Error: Unable to Save!");
        }
    }
    
    public void handleReadFromFile(){
        Catalog loadedList = new Catalog();
        if(loadedList.readFromFile()){
            cdView.displayAllCDSortByTittle(loadedList);
        }else {
            cdView.displayMessage("Error: Unable to load File");
        }
    }
}
