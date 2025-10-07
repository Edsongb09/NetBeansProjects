// Clase Empleado
public class Empleado {
    private int numeroTrabajador;
    private String nombre;
    private String apellido;
    private String area;

    public Empleado(int numeroTrabajador, String nombre, String apellido, String area) {
        this.numeroTrabajador = numeroTrabajador;
        this.nombre = nombre;
        this.apellido = apellido;
        this.area = area;
    }

    // Getters
    public int getNumeroTrabajador() {
        return numeroTrabajador;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public String getArea() {
        return area;
    }
}
