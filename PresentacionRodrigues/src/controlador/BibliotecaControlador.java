/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import java.util.List;
import modelo.Biblioteca;
import modelo.Bibliotecario;
import modelo.Ejemplar;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Socio;

public class BibliotecaControlador {

    private Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
    private Bibliotecario bibliotecario = new Bibliotecario("Ana", "mañana");
    private List<Libro> catalogo = new ArrayList<>();

    public BibliotecaControlador() {
        cargarDatosDeEjemplo();
    }

    private void cargarDatosDeEjemplo() {
        inscribirSocio("María López", "S-100");
        inscribirSocio("Carlos Ruiz", "S-101");
        agregarLibro("Cien años de soledad", 3);
        agregarLibro("Don Quijote de la Mancha", 2);
        agregarLibro("El principito", 1);
        Socio maria = biblioteca.buscarSocio("S-100");
        maria.pedirPrestamo(catalogo.get(2).ejemplarLibre());
    }

    public String getNombreBiblioteca() {
        return biblioteca.getNombre();
    }

    public boolean inscribirSocio(String nombre, String codigo) {
        if (biblioteca.buscarSocio(codigo) != null) {
            return false;
        }
        biblioteca.inscribir(new Socio(nombre, codigo));
        return true;
    }

    public void agregarLibro(String titulo, int cantidadEjemplares) {
        Libro libro = new Libro(titulo);
        for (int i = 2; i <= cantidadEjemplares; i++) {
            libro.agregarEjemplar(i);
        }
        catalogo.add(libro);
    }

    public List<String> listarLibros() {
        List<String> lista = new ArrayList<>();
        for (int i = 0; i < catalogo.size(); i++) {
            Libro libro = catalogo.get(i);
            int libres = 0;
            for (Ejemplar e : libro.getEjemplares()) {
                if (e.estaLibre()) {
                    libres++;
                }
            }
            lista.add((i + 1) + ". " + libro.getTitulo() + " (" + libres + " libres de " + libro.getEjemplares().size() + ")");
        }
        return lista;
    }

    public String prestar(String codigoSocio, int posicionLibro) {
        Socio socio = biblioteca.buscarSocio(codigoSocio);
        if (socio == null) {
            return "No existe un socio con ese código.";
        }
        if (posicionLibro < 1 || posicionLibro > catalogo.size()) {
            return "Número de libro no válido.";
        }
        Ejemplar libre = catalogo.get(posicionLibro - 1).ejemplarLibre();
        if (libre == null) {
            return "No hay ejemplares libres de ese libro.";
        }
        Prestamo prestamo = socio.pedirPrestamo(libre);
        return bibliotecario.registrar(prestamo);
    }

    public String renovar(String codigoSocio, int numeroPrestamo) {
        Socio socio = biblioteca.buscarSocio(codigoSocio);
        if (socio == null) {
            return "No existe un socio con ese código.";
        }
        List<Prestamo> lista = socio.getPrestamos();
        if (numeroPrestamo < 1 || numeroPrestamo > lista.size()) {
            return "Número de préstamo no válido.";
        }
        Prestamo prestamo = lista.get(numeroPrestamo - 1);
        prestamo.renovar();
        return "Préstamo renovado. Nueva fecha: " + prestamo.getFecha();
    }

    public List<String> prestamosDe(String codigoSocio) {
        Socio socio = biblioteca.buscarSocio(codigoSocio);
        if (socio == null) {
            return null;
        }
        List<String> lineas = new ArrayList<>();
        int numero = 1;
        for (Prestamo prestamo : socio.getPrestamos()) {
            lineas.add(numero + ". " + tituloDe(prestamo.getEjemplar()) + ", ejemplar "
                    + prestamo.getEjemplar().getNumero() + ", devolver el " + prestamo.getFecha());
            numero++;
        }
        return lineas;
    }

    private String tituloDe(Ejemplar ejemplar) {
        for (Libro libro : catalogo) {
            if (libro.getEjemplares().contains(ejemplar)) {
                return libro.getTitulo();
            }
        }
        return "(libro desconocido)";
    }
}
