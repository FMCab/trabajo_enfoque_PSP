/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package concesionario;

/**
 *
 * @author Fran
 */
import java.util.concurrent.Semaphore;

public class Concesionario {

    private Semaphore semaforoVehiculos = new Semaphore(4, true);
    private boolean[] vehiculos = new boolean[4]; // false = libre, true = ocupado

    public int cogerVehiculo(String nombreCliente) throws InterruptedException {
        semaforoVehiculos.acquire(); //  espera si no hay vehículos

        synchronized (this) {
            for (int i = 0; i < vehiculos.length; i++) {
                if (!vehiculos[i]) {
                    vehiculos[i] = true;
                    System.out.println(nombreCliente +
                            " ... probando vehículo ... " + i);
                    return i;
                }
            }
        }
        return -1; // no debería ocurrir
    }

    public void devolverVehiculo(String nombreCliente, int numeroVehiculo) {
        synchronized (this) {
            vehiculos[numeroVehiculo] = false;
            System.out.println(nombreCliente +
                    " ... terminó de probar el vehículo ... " + numeroVehiculo);
        }
        semaforoVehiculos.release(); //  libera el permiso
    }
}
