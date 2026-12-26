/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.asociacion.Cliente;
import modelo.asociacion.Pedido;

public class MainAsociacion {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Maria Torres");
        Pedido p1 = new Pedido(101, cliente1);
        
        p1.mostrarPedido();
    }
}