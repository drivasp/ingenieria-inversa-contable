/*   */ package contable;
/*   */ import java.math.BigDecimal;
/*   */ 
/*   */ public class Factura {
/*   */   public Factura(BigDecimal paramBigDecimal1, BigDecimal paramBigDecimal2, BigDecimal paramBigDecimal3, BigDecimal paramBigDecimal4) {
/* 6 */     this.subtotal = paramBigDecimal1; this.descuento = paramBigDecimal2; this.baseImponible = paramBigDecimal3; this.iva = paramBigDecimal4; this.total = paramBigDecimal3.add(paramBigDecimal4);
/*   */   }
/*   */   
/*   */   public final BigDecimal subtotal;
/*   */   public final BigDecimal descuento;
/*   */   public final BigDecimal baseImponible;
/*   */   public final BigDecimal iva;
/*   */   public final BigDecimal total;
/*   */ }


/* Location:              C:\Users\Deyver\Documents\examen Mantenimiwnto\Ingenieria_Inversa\original\AplicacionContable.jar!\contable\Factura.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */