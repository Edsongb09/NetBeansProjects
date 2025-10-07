import java.util.ArrayList;

public class Inventario {
    private ArrayList<ProductoElectronico> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectronico producto) {
        productos.add(producto);
    }

    public void mostrarProductos() {
        System.out.println("\nLista de Productos:");
        for (ProductoElectronico producto : productos) {
            if (producto instanceof Lavadora) {
                Lavadora lavadora = (Lavadora) producto;
                System.out.println("Tipo: Lavadora, Marca: " + lavadora.getMarca() + ", Modelo: " + lavadora.getModelo() +
                        ", Costo: $" + lavadora.getCosto());
            } else if (producto instanceof Televisor) {
                Televisor televisor = (Televisor) producto;
                System.out.println("Tipo: Televisor, Marca: " + televisor.getMarca() + ", Modelo: " + televisor.getModelo() +
                        ", Costo: $" + televisor.getCosto());
            }
        }
    }

    public boolean venderProducto(String numeroSerie) {
        for (ProductoElectronico producto : productos) {
            if (producto.getNumeroSerie().equals(numeroSerie)) {
                productos.remove(producto);
                System.out.println("Producto vendido: " + producto.getMarca() + " " + producto.getModelo());
                return true;
            }
        }
        System.out.println("Producto no encontrado.");
        return false;
    }

    // Getters
    public ArrayList<ProductoElectronico> getProductos() {
        return productos;
    }
}

