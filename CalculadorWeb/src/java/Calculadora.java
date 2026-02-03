/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author sandr
 */
public class Calculadora {


    public double calcular(double a, double b, String operacion) {

        if (operacion.equals("suma")) {
            return a + b;
        }

        if (operacion.equals("resta")) {
            return a - b;
        }

        if (operacion.equals("multiplicacion")) {
            return a * b;
        }

        if (operacion.equals("division")) {
            if (b != 0) {
                return a / b;
            }
        }

        return 0;
    }
}
    

