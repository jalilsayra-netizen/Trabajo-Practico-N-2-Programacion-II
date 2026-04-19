package tpn2;
public class Gestordeempleados {
    private String nombre;
    private String puesto;
    private double salario;

    public Gestordeempleados(String nombre, String puesto, double salario) {
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
    }

    public void aumentarSalario(double porcentaje) {
        if (porcentaje > 0) {
            double aumento = this.salario * (porcentaje / 100);
            this.salario += aumento;
            System.out.println("Aumento aplicado del " + porcentaje + "%.");
        }
    }

    public void mostrarempleado() {
        System.out.println("Empleado: " + nombre);
        System.out.println("Puesto: " + puesto);
        System.out.println("Salario Actual: $" + salario);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        Gestordeempleados emp = new Gestordeempleados("Juan Pérez", "Desarrollador", 50000.0);

        System.out.println("--- DATOS INICIALES ---");
        emp.mostrarempleado();

        emp.aumentarSalario(10);

        System.out.println("--- DATOS TRAS AUMENTO ---");
        emp.mostrarempleado();
    }
}