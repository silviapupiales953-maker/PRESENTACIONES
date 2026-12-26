/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private String nombre;
    private List<Socio> socios = new ArrayList<>();

    public Biblioteca(String nombre) {
        this.nombre = nombre;
    }

    public void inscribir(Socio socio) {
        socios.add(socio);
    }

    public Socio buscarSocio(String codigo) {
        for (Socio socio : socios) {
            if (socio.getCodigo().equals(codigo)) {
                return socio;
            }
        }
        return null;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Socio> getSocios() {
        return socios;
    }
}

