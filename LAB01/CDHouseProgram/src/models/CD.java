/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.io.Serializable;

/**
 *
 * @author Duy Pham
 */
public class CD implements Serializable{

    private String id;
    private String title;
    private String collectionName;
    private String type;
    private double unitPrice;
    private int publishingYear;

    public CD() {
    }

    public CD(String id, String title, String collectionName, String type, double unitPrice, int publishingYear) {
        this.id = id;
        this.title = title;
        this.collectionName = collectionName;
        this.type = type;
        this.unitPrice = unitPrice;
        this.publishingYear = publishingYear;
    }

    /**
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * @param id the id to set
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * @return the title
     */
    public String getTitle() {
        return title;
    }

    /**
     * @param title the title to set
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * @return the collectionName
     */
    public String getCollectionName() {
        return collectionName;
    }

    /**
     * @param collectionName the collectionName to set
     */
    public void setCollectionName(String collectionName) {
        this.collectionName = collectionName;
    }

    /**
     * @return the type
     */
    public String getType() {
        return type;
    }

    /**
     * @param type the type to set
     */
    public void setType(String type) {
        this.type = type;
    }

    /**
     * @return the unitPrice
     */
    public double getUnitPrice() {
        return unitPrice;
    }

    /**
     * @param unitPrice the unitPrice to set
     */
    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    /**
     * @return the publishingYear
     */
    public int getPublishingYear() {
        return publishingYear;
    }

    /**
     * @param publishingYear the publishingYear to set
     */
    public void setPublishingYear(int publishingYear) {
        this.publishingYear = publishingYear;
    }

    @Override
    public String toString() {
        return String.format("| %-5s | %-20s | %-15s | %-6s | %-10.2f | %-15d |", id, title, collectionName, type, unitPrice, publishingYear);
    }
}
