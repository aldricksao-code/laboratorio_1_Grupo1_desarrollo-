public class Name {

    // Constantes para colores ANSI
    public static final String VERDE = "\u001B[32m";
    public static final String RESET = "\u001B[0m";

    public static void main(String[] args) {

        String nombre = "Ameth";

        System.out.println("Bienvenido, " + VERDE + nombre + RESET);
    }
}
