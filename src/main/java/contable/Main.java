package contable;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.math.BigDecimal;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::mostrar);
    }

    public static void mostrar() {
        JFrame ventana = new JFrame("Aplicacion de Facturacion Contable");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel contenido = new JPanel(new BorderLayout(12, 12));
        contenido.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));

        JPanel formulario = new JPanel(new GridLayout(3, 2, 8, 8));
        JTextField txtProducto = new JTextField("Monitor");
        JTextField txtPrecio = new JTextField("125.00");
        JTextField txtCantidad = new JTextField("4");
        formulario.add(new JLabel("Producto"));
        formulario.add(txtProducto);
        formulario.add(new JLabel("Precio unitario ($)"));
        formulario.add(txtPrecio);
        formulario.add(new JLabel("Cantidad"));
        formulario.add(txtCantidad);

        JTextArea txtResultado = new JTextArea(7, 30);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JButton btnCalcular = new JButton("Calcular factura");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnSalir = new JButton("Salir");

        btnCalcular.addActionListener(e -> {
            try {
                if (txtProducto.getText().trim().isEmpty()) {
                    throw new IllegalArgumentException("Ingrese el producto.");
                }
                BigDecimal precio = new BigDecimal(txtPrecio.getText().trim().replace(',', '.'));
                int cantidad = Integer.parseInt(txtCantidad.getText().trim());
                Factura factura = new Calculadora().calcular(precio, cantidad);
                txtResultado.setText("Subtotal:       $" + factura.subtotal
                        + "\nDescuento:      $" + factura.descuento
                        + "\nBase imponible: $" + factura.baseImponible
                        + "\nIVA (15%):      $" + factura.iva
                        + "\nTotal:          $" + factura.total);
            } catch (IllegalArgumentException ex) {
                txtResultado.setText("");
                JOptionPane.showMessageDialog(ventana, "Verifique los datos ingresados.", "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        btnLimpiar.addActionListener(e -> {
            txtProducto.setText("");
            txtPrecio.setText("");
            txtCantidad.setText("");
            txtResultado.setText("");
        });

        btnSalir.addActionListener(e -> ventana.dispose());

        JPanel botones = new JPanel();
        botones.add(btnCalcular);
        botones.add(btnLimpiar);
        botones.add(btnSalir);

        contenido.add(formulario, BorderLayout.NORTH);
        contenido.add(new JScrollPane(txtResultado), BorderLayout.CENTER);
        contenido.add(botones, BorderLayout.SOUTH);

        ventana.setContentPane(contenido);
        ventana.pack();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}
