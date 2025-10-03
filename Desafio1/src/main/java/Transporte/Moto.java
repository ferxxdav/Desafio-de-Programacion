package Transporte;

public class Moto extends Vehiculos implements CapacidadVehiculo {
    private String tipo;

    public Moto(String marca, String modelo, int year) {
        this(marca, modelo, year, "Desconocido");
    }

    public Moto(String marca, String modelo, int year, String tipo) {
        super(marca, modelo, year);
        this.tipo = tipo;
    }

    @Override
    public void arrancar() {
        System.out.println("La moto " + marca + " esta acelerando y va a 160Km/h.");
    }

    @Override
    public void detener() {
        System.out.println("La moto " + marca + " se ha detenido.");
    }

    @Override
    public int capacidadTransporte() {
        return 2;
    }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}
