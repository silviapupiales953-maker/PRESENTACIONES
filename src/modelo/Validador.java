/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */

//regla ^09[0-9]{8}$ 
//verifica que el número celular empiece con 09 y tenga 8 números más.
import java.util.regex.Pattern;

//utiliso boolean porque  solo tiene dos respuestas posibles: Sí o No 
public class Validador {

    public static boolean validarCelular(String numero) {
        // Patrón: Empieza con '09' + 8 dígitos del 0 al 9
        String regla = "^09[0-9]{8}$";
        return Pattern.matches(regla, numero);
    }
}
