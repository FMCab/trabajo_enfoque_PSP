/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concesionario;

 
    public class Cliente implements Runnable {

    private String nombre;
    private Concesionario concesionario;

    public Cliente(String nombre, Concesionario concesionario) {
        this.nombre = nombre;
        this.concesionario = concesionario;
    }

    @Override
    public void run() {
        try {
            int vehiculo = concesionario.cogerVehiculo(nombre);

            // Simula el tiempo de prueba del coche
            Thread.sleep((long) (Math.random() * 3000 + 2000));

            concesionario.devolverVehiculo(nombre, vehiculo);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
    

