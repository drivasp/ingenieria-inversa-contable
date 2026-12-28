/*    */ package contable;
/*    */ import javax.swing.JPanel;
/*    */ import javax.swing.JTextField;
/*    */ 
/*    */ public class Main {
/*    */   public static void main(String[] paramArrayOfString) {
/*  7 */     SwingUtilities.invokeLater(Main::mostrar);
/*    */   }
/*    */   public static void mostrar() {
/* 10 */     JFrame jFrame = new JFrame("Aplicacion de Facturacion Contable");
/* 11 */     jFrame.setDefaultCloseOperation(3);
/* 12 */     JPanel jPanel1 = new JPanel(new BorderLayout(12, 12));
/* 13 */     jPanel1.setBorder(BorderFactory.createEmptyBorder(18, 18, 18, 18));
/* 14 */     JPanel jPanel2 = new JPanel(new GridLayout(3, 2, 8, 8));
/* 15 */     JTextField jTextField1 = new JTextField("Monitor");
/* 16 */     JTextField jTextField2 = new JTextField("125.00");
/* 17 */     JTextField jTextField3 = new JTextField("4");
/* 18 */     jPanel2.add(new JLabel("Producto")); jPanel2.add(jTextField1);
/* 19 */     jPanel2.add(new JLabel("Precio unitario ($)")); jPanel2.add(jTextField2);
/* 20 */     jPanel2.add(new JLabel("Cantidad")); jPanel2.add(jTextField3);
/* 21 */     JTextArea jTextArea = new JTextArea(7, 30);
/* 22 */     jTextArea.setEditable(false); jTextArea.setFont(new Font("Monospaced", 0, 14));
/* 23 */     JButton jButton1 = new JButton("Calcular factura");
/* 24 */     JButton jButton2 = new JButton("Limpiar");
/* 25 */     JButton jButton3 = new JButton("Salir");
/* 26 */     jButton1.addActionListener(paramActionEvent -> {
/*    */           
/*    */           try { if (paramJTextField1.getText().trim().isEmpty())
/*    */               throw new IllegalArgumentException("Ingrese el producto.");  Factura factura = (new Calculadora()).calcular(new BigDecimal(paramJTextField2.getText().trim().replace(',', '.')), Integer.parseInt(paramJTextField3.getText().trim()));
/*    */             paramJTextArea.setText("Subtotal:       $" + factura.subtotal + "\nDescuento:      $" + factura.descuento + "\nBase imponible: $" + factura.baseImponible + "\nIVA (15%):      $" + factura.iva + "\nTotal:          $" + factura.total); }
/* 31 */           catch (IllegalArgumentException illegalArgumentException) { paramJTextArea.setText(""); JOptionPane.showMessageDialog(paramJFrame, "Verifique los datos ingresados.", "Error", 0); }
/*    */         
/* 33 */         }); jButton2.addActionListener(paramActionEvent -> { paramJTextField1.setText(""); paramJTextField2.setText(""); paramJTextField3.setText(""); paramJTextArea.setText("");
/* 34 */         }); jButton3.addActionListener(paramActionEvent -> paramJFrame.dispose());
/* 35 */     JPanel jPanel3 = new JPanel(); jPanel3.add(jButton1); jPanel3.add(jButton2); jPanel3.add(jButton3);
/* 36 */     jPanel1.add(jPanel2, "North"); jPanel1.add(new JScrollPane(jTextArea), "Center"); jPanel1.add(jPanel3, "South");
/* 37 */     jFrame.setContentPane(jPanel1); jFrame.pack(); jFrame.setLocationRelativeTo(null); jFrame.setVisible(true);
/*    */   }
/*    */ }


/* Location:              C:\Users\Deyver\Documents\examen Mantenimiwnto\Ingenieria_Inversa\original\AplicacionContable.jar!\contable\Main.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */