/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tools;

import java.util.Scanner;
import models.Product;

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

    public double getUnitPrice(String mess, boolean isUpdate) {
        String result;
        double unitPrice;
        boolean more = true;
        do {
            if (isUpdate) {
                result = inputOptionalAndLoop(mess, Acceptable.UNIT_PRICE_VALID);
            } else {
                result = inputAndLoop(mess, Acceptable.UNIT_PRICE_VALID);
            }
            if (result.equalsIgnoreCase("")) {
                unitPrice = -1;
                return unitPrice;
            }
            unitPrice = Double.parseDouble(result);
            more = !(unitPrice <= 10000 && unitPrice >= 0);
            if (more) {
                System.out.println("\u001B[31m" + "Invalid unit price, only from 0 - 10000!" + "\u001B[0m");
            }
        } while (more);
        return unitPrice;
    }

    public int getQuantity(String mess, boolean isUpdate) {
        String result;
        int quantity;
        boolean more = true;
        do {
            if (isUpdate) {
                result = inputOptionalAndLoop(mess, Acceptable.INTEGER_VALID);
            } else {
                result = inputAndLoop(mess, Acceptable.INTEGER_VALID);
            }
            if (result.equalsIgnoreCase("")) {
                quantity = -1;
                return quantity;
            }
            quantity = Integer.parseInt(result);
            more = !(quantity <= 1000 && quantity >= 1);
            if (more) {
                System.out.println("\u001B[31m" + "Invalid quantity, only from 0 - 1000!" + "\u001B[0m");
            }
        } while (more);
        return quantity;
    }

    public String inputAndLoop(String mess, String pattern) {
        String result = "";
        boolean more = true;
        do {
            result = getString(mess);
            more = !Acceptable.isValid(result, pattern);
            if (more) {
                System.out.println("\u001B[31m" + "Data is invalid!. Re-enter..." + "\u001B[0m");
            }
        } while (more);
        return result;
    }

    public String inputOptionalAndLoop(String mess, String pattern) {
        String result = "";
        boolean more = true;
        do {
            result = getString(mess);
            if (result.isEmpty()) {
                return "";
            }
            more = !Acceptable.isValid(result, pattern);
            if (more) {
                System.out.println("\u001B[31m" + "Data is invalid!. Re-enter..." + "\u001B[0m");
            }
        } while (more);
        return result;
    }

    public Product enterProductInfo(boolean isUpdate) {
        if (isUpdate) {
            String name = inputOptionalAndLoop("Enter new product's name: ", Acceptable.PRODUCT_NAME_VALID);
            double unitPrice = getUnitPrice("Enter new product's unit price: ", isUpdate);
            int quantity = getQuantity("Enter new product's quantity: ", isUpdate);
            String status = inputOptionalAndLoop("Enter new product's status (available | not available): ", Acceptable.STATUS_VALID);
            if (!name.equalsIgnoreCase("")) {
                name = name.substring(0, 1).toUpperCase() + name.substring(1);
            }
            if (!status.equalsIgnoreCase("")) {
                String formatStatus[] = status.split(" ");
                status = "";
                for (String i : formatStatus) {
                    i = i.substring(0, 1).toUpperCase() + i.substring(1).toLowerCase();
                    status += " " + i;
                }
            }
            return new Product(null, name, unitPrice, quantity, status.trim());
        } else {
            String id = inputAndLoop("Enter product's ID: ", Acceptable.PRODUCT_ID_VALID);
            id = id.toUpperCase();
            String name = inputAndLoop("Enter product's name: ", Acceptable.PRODUCT_NAME_VALID);
            name = name.substring(0, 1).toUpperCase() + name.substring(1);
            double unitPrice = getUnitPrice("Enter product's unit price: ", isUpdate);
            int quantity = getQuantity("Enter quantity: ", isUpdate);
            String status = inputAndLoop("Enter product's status (available | not available): ", Acceptable.STATUS_VALID);
            String formatStatus = "";
            for (String i : status.split(" ")) {
                i = i.substring(0, 1).toUpperCase() + i.substring(1).toLowerCase();
                formatStatus += " " + i;
            }
            return new Product(id, name, unitPrice, quantity, formatStatus.trim());
        }
    }
}
