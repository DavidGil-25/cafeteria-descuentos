package descuento;

/** Interfaz funcional: recibe el total y devuelve el valor del descuento. */
@FunctionalInterface
public interface CalculoDescuento {
    double calcular(double total);
}
