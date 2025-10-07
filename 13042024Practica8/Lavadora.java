// Clase Lavadora que hereda de ProductoElectronico
public class Lavadora extends ProductoElectronico {
    private double pesoMaximoCarga;
    private String dimensiones;
    private String color;

    public Lavadora(String marca, String modelo, String numeroSerie, double pesoMaximoCarga,
                    String dimensiones, String color, double costo) {
        super(marca, modelo, numeroSerie, costo);
        this.pesoMaximoCarga = pesoMaximoCarga;
        this.dimensiones = dimensiones;
        this.color = color;
    }

    // Getters específicos de Lavadora
    public double getPesoMaximoCarga() {
        return pesoMaximoCarga;
    }

    public String getDimensiones() {
        return dimensiones;
    }

    public String getColor() {
        return color;
    }
}

