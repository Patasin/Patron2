package TiposDeOp;

import HUD.Operacion;

public class Dividir implements Operacion {
    @Override
    public double calcular(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error al dividir por cero");
        }
        return a / b;
    }
}
