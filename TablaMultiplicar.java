import java.util.Scanner;

public class TablaMultiplicar {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingresa el número de la tabla: ");
        int numero = entrada.nextInt();

        System.out.println("hasta que numero quieres multiplicar");
        int limite = entrada.nextInt();


        for (int i = 1; i <= limite; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        entrada.close();
    }
}
