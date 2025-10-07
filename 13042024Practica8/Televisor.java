// Clase Televisor que hereda de ProductoElectronico
public class Televisor extends ProductoElectronico {
    private int pulgadasPantalla;
    private String resolucion;

    public Televisor(String marca, String modelo, String numeroSerie, int pulgadasPantalla,
                     String resolucion, double costo) {
        super(marca, modelo, numeroSerie, costo);
        this.pulgadasPantalla = pulgadasPantalla;
        this.resolucion = resolucion;
    }

    // Getters específicos de Televisor
    public int getPulgadasPantalla() {
        return pulgadasPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }
}
