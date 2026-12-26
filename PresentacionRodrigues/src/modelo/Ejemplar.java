/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

public class Ejemplar {
    private int numero;
    private boolean libre = true;

    public Ejemplar(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public boolean estaLibre() {
        return libre;
    }

    public void setLibre(boolean libre) {
        this.libre = libre;
    }
}