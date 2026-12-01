package descuento;

import java.util.ArrayList;
import java.util.List;

/**
 * Aplica las reglas registradas. Para agregar una regla nueva basta con
 * implementar ReglaDescuento y registrarla: no se modifica este código (OCP).
 */
public class GestorDescuentos {
    private final List<ReglaDescuento> reglas = new ArrayList<>();

    public void registrar(ReglaDescuento regla) { reglas.add(regla); }

    /** Devuelve el mejor descuento entre todas las reglas. */
    public double calcularDescuento(double total) {
        return reglas.stream()
                .mapToDouble(r -> r.calcularDescuento(total))
                .max()
                .orElse(0.0);
    }

    public double calcularTotalFinal(double total) {
        return total - calcularDescuento(total);
    }
}
