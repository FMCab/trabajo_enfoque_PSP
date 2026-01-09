/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionario;

/**
 *
 * @author Fran
 */
public class Main {
    
    public static void main(String[] args) {

        Concesionario concesionario = new Concesionario();

        for (int i = 1; i <= 9; i++) {
            Thread cliente = new Thread(
                    new Cliente("Cliente_" + i, concesionario)
            );
            cliente.start();
        }
    }
}

