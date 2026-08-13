/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.ArrayList;
import tools.Acceptable;
import tools.Inputter;

/**
 *
 * @author Duy Pham
 */
public class MenuView extends ArrayList<String>{
    private Inputter ndl;
    
    public MenuView() {
        ndl = new Inputter();
    }
    
    public void addItem(String s){
        this.add(s);
    }
    
    public int showMenuAndGetChoice(){
        for(String i : this){
            System.out.println(i);
        }
        return Integer.parseInt(ndl.inputAndLoop("choice: ", Acceptable.INTEGER_VALID));
    }
}
