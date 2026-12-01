package descuento;

/** Si el total es mayor a $10 aplica 15 %; de lo contrario 0 %. */
public class DescuentoPorMonto implements ReglaDescuento {

    // Expresión lambda que calcula el descuento
    private final CalculoDescuento calculo =
            total -> total > 10 ? total * 0.15 : total * 0.0;

    @Override
    public String getNombre() { return "Descuento por monto (>$10 = 15%)"; }

    @Override
    public double calcularDescuento(double total) {
        return calculo.calcular(total);
    }
}
