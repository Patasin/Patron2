package Info;
import HUD.Operacion;

public class Calcular {
    private Operacion estrategia;

    public void setEstrategia(Operacion estrategia) {
        this.estrategia = estrategia;
    }

    public double calcular(double a, double b) {
        if (estrategia == null) {
            throw new IllegalStateException("Error en el calculo");
        } else {
        return estrategia.calcular(a, b); 
        }
    }
}
