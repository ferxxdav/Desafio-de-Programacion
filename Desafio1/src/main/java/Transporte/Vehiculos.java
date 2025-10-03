package Transporte;

public abstract class Vehiculos {
    protected String marca;
    protected String modelo;
    protected int year;

    public Vehiculos(String marca, String modelo, int year) {
        this.marca = marca;
        this.modelo = modelo;
        this.year = year;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAnio() { return year; }
    public void setAnio(int year) { this.year = year; }

    public abstract void arrancar();
    public abstract void detener();

    public String getInfo() {
        return "Informacion: Marca = " + marca + ", Modelo = " + modelo + ", Year = " + year;
    }
}
