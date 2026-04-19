package tpn2;
public class CuentaBancaria {
        private String numeroCuenta;
        private String titular;
        private double saldo;

        public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
            this.numeroCuenta = numeroCuenta;
            this.titular = titular;
            this.saldo = saldoInicial;
        }

        public void depositar(double cantidad) {
            this.saldo += cantidad;
        }

        public void retirar(double cantidad) {
            if (cantidad <= saldo) {
                this.saldo -= cantidad;
            } else {
                System.out.println("Saldo Insuficiente");
            }
        }

        public double consultarSaldo() {
            return this.saldo;
        }

        public static void main(String[] args) {
            CuentaBancaria miCuenta = new CuentaBancaria("12345", "Tu Nombre", 1000.0);

            System.out.println("Saldo inicial: " + miCuenta.consultarSaldo());

            miCuenta.depositar(500.0);
            System.out.println("Saldo después de depósito: " + miCuenta.consultarSaldo());

            miCuenta.retirar(300.0);
            System.out.println("Saldo después de retiro: " + miCuenta.consultarSaldo());

            System.out.print("Intento retirar 2000: ");
            miCuenta.retirar(2000.0);
        }
    }

