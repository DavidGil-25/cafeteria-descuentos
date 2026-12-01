package modelo;

public class Bebida extends Producto {
    private final String tamano;

    public Bebida(String nombre, double precio, String tamano) {
        super(nombre, precio);
        this.tamano = tamano;
    }

    @Override
    public String getDescripcion() {
        return "Bebida " + getNombre() + " (" + tamano + ") - $" + getPrecio();
    }
}
