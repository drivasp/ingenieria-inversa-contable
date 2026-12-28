/*    */ package contable;
/*    */ import java.math.BigDecimal;
/*    */ 
/*    */ public class Calculadora {
/*    */   public Factura calcular(BigDecimal paramBigDecimal, int paramInt) {
/*  6 */     if (paramBigDecimal.signum() <= 0 || paramInt <= 0) throw new IllegalArgumentException("Ingrese valores positivos."); 
/*  7 */     BigDecimal bigDecimal1 = paramBigDecimal.multiply(BigDecimal.valueOf(paramInt)).setScale(2, RoundingMode.HALF_UP);
/*  8 */     BigDecimal bigDecimal2 = (bigDecimal1.compareTo(new BigDecimal("500")) >= 0) ? new BigDecimal("0.10") : ((bigDecimal1.compareTo(new BigDecimal("100")) >= 0) ? new BigDecimal("0.05") : BigDecimal.ZERO);
/*  9 */     BigDecimal bigDecimal3 = bigDecimal1.multiply(bigDecimal2).setScale(2, RoundingMode.HALF_UP);
/* 10 */     BigDecimal bigDecimal4 = bigDecimal1.subtract(bigDecimal3);
/* 11 */     BigDecimal bigDecimal5 = bigDecimal1.multiply(new BigDecimal("0.15")).setScale(2, RoundingMode.HALF_UP);
/* 12 */     return new Factura(bigDecimal1, bigDecimal3, bigDecimal4, bigDecimal5);
/*    */   }
/*    */ }


/* Location:              C:\Users\Deyver\Documents\examen Mantenimiwnto\Ingenieria_Inversa\original\AplicacionContable.jar!\contable\Calculadora.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */