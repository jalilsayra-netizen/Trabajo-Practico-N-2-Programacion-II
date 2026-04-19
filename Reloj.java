package tpn2;
public class Reloj {
        private int hora;
        private int minutos;
        private int segundos;

        public void establecerHora(int h, int m, int s) {
            this.hora = h;
            this.minutos = m;
            this.segundos = s;
        }

        public void mostrarHora() {
            System.out.printf("%02d:%02d:%02d%n", hora, minutos, segundos);
        }

        public void avanzarSegundo() {
            segundos++;
            if (segundos == 60) {
                segundos = 0;
                minutos++;
                if (minutos == 60) {
                    minutos = 0;
                    hora = (hora + 1) % 24;
                }
            }
        }
        public static void main(String[] args) {
            Reloj miReloj = new Reloj();
            miReloj.establecerHora(23, 59, 58);
            System.out.print("Hora inicial: ");
            miReloj.mostrarHora();

            miReloj.avanzarSegundo();
            miReloj.avanzarSegundo();

            System.out.print("Hora final: ");
            miReloj.mostrarHora();
        }
    }
