package Transporte;

public class Camion extends Vehiculos implements CapacidadVehiculo {
    private double capacidadCarga;

    public Camion(String marca, String modelo, int year, double capacidadCarga) {
        super(marca, modelo, year);
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void arrancar() {
        System.out.println("El camion " + marca + " esta andando .");
    }

    @Override
    public void detener() {
        System.out.println("El camion " + marca + " ha frenado completamente.");
    }

    @Override
    public int capacidadTransporte() {
        return (int) capacidadCarga;
    }

    public double getCapacidadCarga() { return capacidadCarga; }
    public void setCapacidadCarga(double capacidadCarga) { this.capacidadCarga = capacidadCarga; }
}
