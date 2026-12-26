/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

/**
 *
 * @author Dell
 */

import java.util.Scanner;
import modelo.Mago;
import modelo.Validador;

public class VistaJuego {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingresa el nombre del personaje: ");
        String nombre = teclado.nextLine();

        System.out.print("Ingresa el celular (ej. 0987654321): ");
        String celular = teclado.nextLine();

        System.out.println("\n--- VALIDANDO CON EXPRESIÓN REGULAR ---");
        if (Validador.validarCelular(celular)) {
            System.out.println("✅ Celular válido. Creando personaje...\n");

            Mago miMago = new Mago(nombre, celular);

            System.out.println("--- MÉTODOS DE CLASE ABSTRACTA ---");
            System.out.println(miMago.saludar());
            System.out.println(miMago.atacar());

            System.out.println("\n--- MÉTODO DE INTERFAZ (CONTRATO) ---");
            System.out.println(miMago.play());
        } else {
            System.out.println("❌ Error: El celular debe empezar con 09 y tener 10 dígitos.");
        }

        teclado.close();
    }
}
