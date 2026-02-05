import java.util.Scanner;

public class ejemplo1 {

    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.println("dame un numero");
        double num1 = sc.nextDouble();

        System.out.println("dame un numero");
        double num2 = sc.nextDouble();

        double suma = num1 + num2;
        double resta =  num1 - num2;
        double multiplicacion = num1 * num2;
        double division = num1 / num2;

        System.out.println("Suma:" + suma);
        System.out.println("Resta:" + resta);
        System.out.println("Multiplicacion:" + multiplicacion);
        System.out.println("Division:" + division);

        sc.close();








        
    }

    
}

