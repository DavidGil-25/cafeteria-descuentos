package descuento;

/** Abstracción para el principio abierto/cerrado (OCP). */
public interface ReglaDescuento {
    String getNombre();
    double calcularDescuento(double total);
}
