package Transporte;

public class Carro extends Vehiculos implements CapacidadVehiculo {
    private int numeroPuertas;

    public Carro(String marca, String modelo, int year, int numeroPuertas) {
        super(marca, modelo, year);
        this.numeroPuertas = numeroPuertas;
    }

    @Override
    public void arrancar() {
        System.out.println("El carro " + marca + " esta andando y va a 230Km/h.");
    }

    @Override
    public void detener() {
        System.out.println("El carro " + marca + " se ha detenido.");
    }

    @Override
    public int capacidadTransporte() {
        return 2;
    }

    public String getInfo(boolean incluirDetalles) {
        if (incluirDetalles) {
            return super.getInfo() + "\n\nDetalles del coche: " + numeroPuertas + " puertas";
        } else {
            return super.getInfo();
        }
    }

    public int getNumeroPuertas() { return numeroPuertas; }
    public void setNumeroPuertas(int numeroPuertas) { this.numeroPuertas = numeroPuertas; }
}
