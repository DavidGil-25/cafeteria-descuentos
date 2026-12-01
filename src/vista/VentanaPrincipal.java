package vista;

import datos.ConexionBD;
import descuento.DescuentoPorMonto;
import descuento.GestorDescuentos;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

public class VentanaPrincipal extends JFrame {
    private final JTextField txtMonto = new JTextField(10);
    private final JButton btnCalcular = new JButton("Calcular Descuento");
    private final JTextArea txtResultado = new JTextArea(12, 40);
    private final GestorDescuentos gestor;

    public VentanaPrincipal(GestorDescuentos gestor) {
        super("Cafetería - Gestión de descuentos");
        this.gestor = gestor;
        construirInterfaz();
        txtResultado.setText(ConexionBD.probarConexion() + "\n");
    }

    private void construirInterfaz() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel arriba = new JPanel(new FlowLayout(FlowLayout.LEFT));
        arriba.add(new JLabel("Monto total ($):"));
        arriba.add(txtMonto);
        arriba.add(btnCalcular);

        txtResultado.setEditable(false);
        panel.add(arriba, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtResultado), BorderLayout.CENTER);

        btnCalcular.addActionListener(e -> calcular());

        setContentPane(panel);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void calcular() {
        try {
            // 1. Obtener el monto
            double total = Double.parseDouble(txtMonto.getText().trim().replace(',', '.'));
            if (total < 0) throw new NumberFormatException();
            // 2. Aplicar la lógica lambda (vía gestor)
            double descuento = gestor.calcularDescuento(total);
            double finalPagar = total - descuento;
            // 3. Mostrar en la GUI
            txtResultado.append(String.format(
                    "Total: $%.2f | Descuento: $%.2f | Total a pagar: $%.2f%n",
                    total, descuento, finalPagar));
        } catch (NumberFormatException ex) {
            txtResultado.append("Monto inválido. Ingrese un número positivo.\n");
        }
    }

    public static void main(String[] args) {
        GestorDescuentos gestor = new GestorDescuentos();
        gestor.registrar(new DescuentoPorMonto());
        SwingUtilities.invokeLater(() -> new VentanaPrincipal(gestor).setVisible(true));
    }
}
