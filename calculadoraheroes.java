import java.util.Scanner;

public class calculadoraheroes {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char repetir;

        // Números iniciales
        System.out.print("Ingrese el primer número: ");
        double num1 = sc.nextDouble();

        System.out.print("Ingrese el segundo número: ");
        double num2 = sc.nextDouble();

        // Operaciones básicas (una sola vez)
        System.out.println("\nResultados:");
        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicación: " + (num1 * num2));

        // División repetida con nuevos valores
        do {
            if (num2 != 0) {
                System.out.println("División: " + (num1 / num2));
            } else {
                System.out.println("No se puede dividir entre cero ❌");
            }

            System.out.print("\n¿Desea hacer otra división? (s/n): ");
            repetir = sc.next().charAt(0);

            if (repetir == 's') {
                System.out.print("Ingrese el nuevo dividendo: ");
                num1 = sc.nextDouble();

                System.out.print("Ingrese el nuevo divisor: ");
                num2 = sc.nextDouble();
            }

        } while (repetir == 's');

        System.out.println("\nPrograma finalizado");

        sc.close();
    }
}
