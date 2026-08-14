/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.ArrayList;
import java.util.Comparator;
import models.CD;
import tools.Acceptable;
import tools.Inputter;

/**
 *
 * @author Duy Pham
 */
public class CDView extends ArrayList<String>{

    private Inputter ndl;
    private final String HEADER_TABLE = String.format("-----------------------------------------------------------------------------------------------\n"
            + "| %-5s | %-25s | %-15s | %-6s | %-10s | %-15s |\n"
            + "-----------------------------------------------------------------------------------------------", "ID", "Title", "Collection Name", "Type", "Unit price", "Publishing year");
    private final String FOOTER_TABLE = "-----------------------------------------------------------------------------------------------";
    
    public void addItem(String s){
        this.add(s);
    }

    public CDView() {
        ndl = new Inputter();
    }

    public CD getCDInputFromUser() {
        return ndl.enterCDInfo(false);
    }

    public String getCDTitleFromUser() {
        return ndl.inputAndLoop("Enter Title to search: ", Acceptable.CD_TITLE_VALID);
    }
    
    public String getCDIdFromUser(String mess){
        return ndl.inputAndLoop(mess, Acceptable.CD_ID_VALID);
    }

    public void displayMessage(String mess) {
        System.out.println(mess);
    }

    public void displayCD(CD c) {
        System.out.println("-------------------------");
        System.out.println("ID: " + c.getId());
        System.out.println("Title: " + c.getTitle());
        System.out.println("Collection name: " + c.getCollectionName());
        System.out.println("Type: " + c.getType());
        System.out.println("Unit price: " + c.getUnitPrice());
        System.out.println("Publishing year: " + c.getPublishingYear());
        System.out.println("--------------------------");
    }

    public void displayAllCD(ArrayList<CD> l) {
        System.out.println(HEADER_TABLE);
        for (CD c : l) {
            System.out.println(c);
        }
        System.out.println(FOOTER_TABLE);
    }
    
    public void displayAllCDSortByTittle(ArrayList<CD> l){
        l.sort(Comparator.comparing(CD::getTitle));
        displayAllCD(l);
    }
    
    public void displayAllCDSortByID(ArrayList<CD> l){
        l.sort(Comparator.comparing(CD::getId));
        displayAllCD(l);
    }
    
    public int showMenuAndGetChoice(){
        for(String i : this){
            System.out.println(i);
        }
        return Integer.parseInt(ndl.inputAndLoop("choice: ", Acceptable.INTEGER_VALID));
    }
    
    public String askUserYN(){
        return ndl.inputAndLoop("Do you want to continue (Y/N) ?: ", Acceptable.YESNO_VALID).toLowerCase();
    }
    
    public CD getNewCDInformation(){
        return ndl.enterCDInfo(true);
    }
}
