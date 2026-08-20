/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package tools;

/**
 *
 * @author Duy Pham
 */
public interface Acceptable {
    public final String INTEGER_VALID = "^\\d+$";
    public final String PRODUCT_ID_VALID = "^[Pp]\\d{3}$";
    public final String PRODUCT_NAME_VALID = "^\\S{5,20}$";
    public final String STRING_VALID = "^\\S{1,20}$";
    public final String UNIT_PRICE_VALID = "^\\d+(\\.\\d+)?$";
    public final String STATUS_VALID = "(?i)^(Available|Not Available)$";
    public final String YESNO_VALID = "^[YyNn]$";
    
    
    public static boolean isValid(String data, String pattern){
        return data.matches(pattern);
    }
}
