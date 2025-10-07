public class Menu {
    public static void main(String[] args) {
        // Crear empleado
        Empleado empleadoActual = new Empleado(123, "Juan", "Pérez", "Ventas");

        // Crear inventario y agregar algunos productos
        Inventario inventario = new Inventario();
        inventario.agregarProducto(new Lavadora("Samsung", "1234", "S123", 8.5,
                                                "60x60x80", "Blanca", 500.0));
        inventario.agregarProducto(new Televisor("Sony", "Bravia", "T456", 50,
                                                  "4K", 1000.0));

        // Mostrar información del empleado
        System.out.println("Empleado:");
        System.out.println("Número de trabajador: " + empleadoActual.getNumeroTrabajador());
        System.out.println("Nombre: " + empleadoActual.getNombre() + " " + empleadoActual.getApellido());
        System.out.println("Área: " + empleadoActual.getArea());

        // Mostrar listas de productos
        inventario.mostrarProductos();

        // Ejemplo de venta
        String numeroSerieVendido = "S123"; // Número de serie de la lavadora vendida
        if (inventario.venderProducto(numeroSerieVendido)) {
            // Realizar acciones adicionales después de la venta
        } else {
            // Manejar caso cuando el producto no se encuentra
        }

        // Mostrar lista de productos actualizada después de la venta
        inventario.mostrarProductos();
    }
}
