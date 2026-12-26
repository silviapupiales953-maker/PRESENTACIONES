/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

public class Libro {
    private String titulo;
    private List<Ejemplar> ejemplares = new ArrayList<>();

    public Libro(String titulo) {
        this.titulo = titulo;
        agregarEjemplar(1);
    }

    public void agregarEjemplar(int numero) {
        ejemplares.add(new Ejemplar(numero));
    }

    public Ejemplar ejemplarLibre() {
        for (Ejemplar ejemplar : ejemplares) {
            if (ejemplar.estaLibre()) {
                return ejemplar;
            }
        }
        return null;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<Ejemplar> getEjemplares() {
        return ejemplares;
    }
}

