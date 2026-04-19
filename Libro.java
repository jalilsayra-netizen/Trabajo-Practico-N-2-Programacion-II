package tpn2;

public class Libro {
        private String titulo;
        private String autor;
        private int paginas;

        public Libro(String titulo, String autor, int paginas) {
            this.titulo = titulo;
            this.autor = autor;
            this.paginas = paginas;
        }

        public void mostrarInformacion() {
            System.out.println("Título: " + titulo);
            System.out.println("Autor: " + autor);
            System.out.println("Páginas: " + paginas);
            System.out.println("---------------------------");
        }

        public static void main(String[] args) {
            // Creamos dos objetos libro para probar
            Libro libro1 = new Libro("El Quijote", "Miguel de Cervantes", 500);
            Libro libro2 = new Libro("Rayuela", "Julio Cortázar", 600);

            System.out.println("--- INFORMACIÓN DE LIBROS ---");
            libro1.mostrarInformacion();
            libro2.mostrarInformacion();
        }
    }
