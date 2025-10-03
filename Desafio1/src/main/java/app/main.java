package app;

import Transporte.*;

public class main {
    public static void main(String[] args) {
        Vehiculos[] flota = new Vehiculos[3];
        flota[0] = new Carro("Lamborghini", "Veneno", 2013, 4);
        flota[1] = new Moto("Ducatti", "StreetFighter V2", 2025, "Deportiva");
        flota[2] = new Camion("Kenworth", "T680 Next Gen", 2022, 10.5);

        for (Vehiculos v : flota) {
            v.arrancar();
            v.detener();
            System.out.println(v.getInfo());

            if (v instanceof Carro c) {
                System.out.println("\n" + c.getInfo(true));
            }
            System.out.println();
        }

        System.out.println("Capacidad de transporte:");
        for (Vehiculos v : flota) {
            if (v instanceof CapacidadVehiculo t) {
                System.out.println(v.getClass().getSimpleName() + ": " + t.capacidadTransporte());
            }
        }
    }
}
