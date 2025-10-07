// Clase abstracta ProductoElectronico
public abstract class ProductoElectronico {
    private String marca;
    private String modelo;
    private String numeroSerie;
    private double costo;

    public ProductoElectronico(String marca, String modelo, String numeroSerie, double costo) {
        this.marca = marca;
        this.modelo = modelo;
        this.numeroSerie = numeroSerie;
        this.costo = costo;
    }

    // Getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public double getCosto() {
        return costo;
    }
}

