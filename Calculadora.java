package tpn2;

public class Calculadora  {

        public double sumar(double a, double b) {
            return a + b;
        }

        public double restar(double a, double b) {
            return a - b;
        }

        public double multiplicar(double a, double b) {
            return a * b;
        }

        public double dividir(double a, double b) {
            if (b != 0) {
                return a / b;
            } else {
                System.out.println("Error: División por cero");
                return 0;
            }
        }

        public static void main(String[] args) {
            Calculadora calculadora = new Calculadora();
            System.out.println("Suma: " + calculadora.sumar(5, 3));
            System.out.println("División: " + calculadora.dividir(10, 2));
        }
    }
