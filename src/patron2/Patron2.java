package patron2;

import HUD.Operacion;
import java.util.Scanner;
import Info.Calcular;
import TiposDeOp.*;


public class Patron2 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        Calcular calculo = new Calcular();

        System.out.print("Coloque el primer numero: ");
        double a = sc.nextDouble();

        System.out.print("Coloque el segundo numero: ");
        double b = sc.nextDouble();

        System.out.println("Operacion: / + - * ");
        String op = sc.next();

        switch (op) {
            case "+":
                calculo.setEstrategia(new Sumar());
                break;
            case "-":
                calculo.setEstrategia(new Restar());
                break;
            case "*":
                calculo.setEstrategia(new Multiplicar());
                break;
            case "/":
                calculo.setEstrategia((Operacion) new Dividir());
                break;
            default:
                System.out.println("Operación inválida");
                return;
        }

        double resultado = calculo.calcular(a, b);
        System.out.println("Resultado: " + resultado);
        
    }
}
