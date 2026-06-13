package Main;
import java.util.Scanner;

public class Gasolina_19 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        double G = 3.30;
        double A = 2.90;

        System.out.println("Quantos litros foram vendidos?");
        double litros = entrada.nextDouble();

        System.out.println("O combustível é G ou A?");
        String tipo = entrada.next();

        if (tipo.equalsIgnoreCase("A")) {

            double resultado = litros * A;
            System.out.println("O resultado é " + resultado);

        } else {

            double resultado = litros * G;
            System.out.println("O resultado é " + resultado);

        }

        entrada.close();
    }
}