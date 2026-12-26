/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import controlador.BibliotecaControlador;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Scanner teclado = new Scanner(System.in);
    private static BibliotecaControlador controlador = new BibliotecaControlador();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");
            switch (opcion) {
                case 1 -> inscribirSocio();
                case 2 -> agregarLibro();
                case 3 -> mostrarLista(controlador.listarLibros(), "No hay libros todavía.");
                case 4 -> pedirPrestamo();
                case 5 -> renovarPrestamo();
                case 6 -> verPrestamos();
                case 0 -> System.out.println("Hasta luego.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n=== " + controlador.getNombreBiblioteca() + " ===");
        System.out.println("1. Inscribir socio");
        System.out.println("2. Agregar libro");
        System.out.println("3. Ver libros");
        System.out.println("4. Pedir préstamo");
        System.out.println("5. Renovar préstamo");
        System.out.println("6. Ver préstamos de un socio");
        System.out.println("0. Salir");
    }

    private static void inscribirSocio() {
        String nombre = leerTexto("Nombre: ");
        String codigo = leerTexto("Código: ");
        if (controlador.inscribirSocio(nombre, codigo)) {
            System.out.println("Socio inscrito.");
        } else {
            System.out.println("Ya existe un socio con ese código.");
        }
    }

    private static void agregarLibro() {
        String titulo = leerTexto("Título: ");
        int cantidad = leerEntero("Cantidad de ejemplares: ");
        controlador.agregarLibro(titulo, Math.max(cantidad, 1));
        System.out.println("Libro agregado.");
    }

    private static void pedirPrestamo() {
        mostrarLista(controlador.listarLibros(), "No hay libros todavía.");
        String codigo = leerTexto("Código del socio: ");
        int libro = leerEntero("Número del libro: ");
        System.out.println(controlador.prestar(codigo, libro));
    }

    private static void renovarPrestamo() {
        String codigo = leerTexto("Código del socio: ");
        int numero = leerEntero("Número del préstamo: ");
        System.out.println(controlador.renovar(codigo, numero));
    }

    private static void verPrestamos() {
        String codigo = leerTexto("Código del socio: ");
        List<String> prestamos = controlador.prestamosDe(codigo);
        if (prestamos == null) {
            System.out.println("No existe un socio con ese código.");
        } else {
            mostrarLista(prestamos, "Ese socio no tiene préstamos.");
        }
    }

    private static void mostrarLista(List<String> lineas, String mensajeVacio) {
        if (lineas.isEmpty()) {
            System.out.println(mensajeVacio);
        } else {
            for (String linea : lineas) {
                System.out.println(linea);
            }
        }
    }

    private static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número válido.");
            }
        }
    }
}

