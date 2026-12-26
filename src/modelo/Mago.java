/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Dell
 */
public class Mago extends Personaje implements Reproducible {

    public Mago(String nombre, String celularContacto) {
        super(nombre, celularContacto);
    }

    // Cumpliendo la Clase Abstracta
    @Override
    public String atacar() {
        return "⚔️ Acción de ataque: ¡" + nombre + " lanza una bola de fuego!";
    }

    // Cumpliendo la Interfaz (Contrato)
    @Override
    public String play() {
        return "🎵 Multimedia: Reproduciendo música épica y video del Mago...";
    }
}