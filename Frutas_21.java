package Main;
import java.util.Scanner;

public class Frutas_21 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.print("Quantidade de morangos (Kg): ");
        double kgMorango = entrada.nextDouble();

        System.out.print("Quantidade de maçãs (Kg): ");
        double kgMaca = entrada.nextDouble();

        double precoMorango;
        double precoMaca;

        if (kgMorango <= 5) {
            precoMorango = 2.50;
        } else {
            precoMorango = 2.20;
        }

        if (kgMaca <= 5) {
            precoMaca = 1.80;
        } else {
            precoMaca = 1.50;
        }

        double total = (kgMorango * precoMorango) +
                       (kgMaca * precoMaca);

        double totalKg = kgMorango + kgMaca;

        if (totalKg > 8 || total > 25) {
            total = total * 0.90;
        }

        System.out.printf("Valor a pagar: R$ %.2f%n", total);

        entrada.close();
    }
}