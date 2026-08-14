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
    public final String COLLECION_NAME_VALID = "(?i)^(game|movie|music)$";
    public final String CD_TYPE_VALID = "(?i)^(audio|video)$";
    public final String UNIT_PRICE_VALID = "^\\d+(\\.\\d+)?$";
    public final String CD_ID_VALID = "^[Cc][Dd]\\d{3}$";
    public final String CD_TITLE_VALID = "^.{2,30}$";
    public final String YESNO_VALID = "^[YyNn]$";
    
    public static boolean isValid(String data, String pattern){
        return data.matches(pattern);
    }
}
