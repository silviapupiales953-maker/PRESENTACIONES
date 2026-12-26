/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.agregacion.Computadora;
import modelo.agregacion.Periferico;

public class MainAgregacion {
    public static void main(String[] args) {
        Periferico mouse = new Periferico("Mouse Optico");
        Computadora pc = new Computadora("HP", mouse);
        
        pc.mostrarEquipo();
        
        // Prueba explicada en el video quitando y volviendo a asignar el objeto:
        pc.setPeriferico(null);
        // Si ejecutas pc.mostrarEquipo() aquí dará error por ser nulo
        
        pc.setPeriferico(mouse);
        pc.mostrarEquipo();
    }
}