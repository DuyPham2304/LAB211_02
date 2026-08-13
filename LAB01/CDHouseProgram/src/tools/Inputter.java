/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;

import models.CD;
import java.util.Scanner;

/**
 *
 * @author Duy Pham
 */
public class Inputter {

    private Scanner sc;

    public Inputter() {
        this.sc = new Scanner(System.in);
    }

    public String getString(String mess) {
        System.out.print(mess);
        return sc.nextLine().trim();
    }

    public int getInt(String mess) {
        int result = 0;
        String temp = getString(mess);
        if (Acceptable.isValid(temp, Acceptable.INTEGER_VALID)) {
            result = Integer.parseInt(temp);
        }
        return result;
    }

    public String inputAndLoop(String mess, String pattern) {
        String result = "";
        boolean more = true;
        do {
            result = getString(mess);
            more = !Acceptable.isValid(result, pattern);
            if (more) {
                System.out.println("Data is invalid!. Re-enter...");
            }
        } while (more);
        return result;
    }

    public String inputOptionalAndLoop(String mess, String pattern) {
        String result = "";
        boolean more = true;
        do {
            result = getString(mess);
            if (result.isEmpty()){
                return "";
            }
            more = !Acceptable.isValid(result, pattern);
            if (more) {
                System.out.println("Data is invalid!. Re-enter...");
            }
        } while (more);
        return result;
    }

    public CD enterCDInfo(boolean isUpdate) {
        if (isUpdate) {
            String title = inputOptionalAndLoop("Enter new CD title: ", Acceptable.CD_TITLE_VALID);
            String collectionName = inputOptionalAndLoop("Enter new collection name: ", Acceptable.COLLECION_NAME_VALID);
            String type = inputOptionalAndLoop("Enter new CD type: ", Acceptable.CD_TYPE_VALID);
            String stringUnitPrice = inputOptionalAndLoop("Enter new CD unit price: ", Acceptable.UNIT_PRICE_VALID);
            double unitPrice;
            if(stringUnitPrice.equals("")){
                unitPrice = -1;
            } else {
                unitPrice = Double.parseDouble(stringUnitPrice);
            }
            String stringPublishingYear = inputOptionalAndLoop("Enter new CD publishing year: ", Acceptable.INTEGER_VALID);
            int publishingYear;
            if(stringPublishingYear.equals("")){
                publishingYear = -1;
            } else {
                publishingYear = Integer.parseInt(stringPublishingYear);
            }
            return new CD(null, title, collectionName, type, unitPrice, publishingYear);
        } else {
            String id = inputAndLoop("Enter CD ID: ", Acceptable.CD_ID_VALID).toUpperCase();
            String title = inputAndLoop("Enter title: ", Acceptable.CD_TITLE_VALID);
            String data[] = title.split(" ");
            title = "";
            for (String i : data) {
                i = i.substring(0, 1).toUpperCase() + i.substring(1).toLowerCase();
                title += " " + i;
            }
            String collectionName = inputAndLoop("Enter CD collection name: ", Acceptable.COLLECION_NAME_VALID).toLowerCase();
            String type = inputAndLoop("Enter CD type: ", Acceptable.CD_TYPE_VALID).toLowerCase();
            double unitPrice = Double.parseDouble(inputAndLoop("Enter unit price: ", Acceptable.UNIT_PRICE_VALID));
            int publishingYear = Integer.parseInt(inputAndLoop("Enter publishing year: ", Acceptable.INTEGER_VALID));
            return new CD(id, title.trim(), collectionName, type, unitPrice, publishingYear);
        }
    }
}
