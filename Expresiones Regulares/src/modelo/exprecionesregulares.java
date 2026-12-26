/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Dell
 */
public class exprecionesregulares {
    public static void main(String[] args) {

        // 1. Borrar todas las veces que sale "la"
        System.out.println("--- 1. Borrar palabra repetida ---");
        String texto1 = "la casa y la puerta";
        Pattern regla1 = Pattern.compile("la");
        Matcher buscador1 = regla1.matcher(texto1);
        System.out.println(buscador1.replaceAll(""));


    }
}
