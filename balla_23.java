package Main;

import java.util.Scanner;

public class balla_23 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Qual produto você comprou:");
        String produto = entrada.nextLine();

        System.out.println("Quantidade comprada:");
        int quantidade = entrada.nextInt();

        System.out.println("Preço unitário:");
        double preco = entrada.nextDouble();

        double total = quantidade * preco;
        double desconto;

        if (quantidade <= 5) {
            desconto = total * 0.02;

        } else if (quantidade <= 10) {
            desconto = total * 0.03;

        } else {
            desconto = total * 0.05;
        }

        double totalAPagar = total - desconto;

        System.out.println("Produto: " + produto);
        System.out.println("Total: " + total);
        System.out.println("Desconto: " + desconto);
        System.out.println("Total a pagar: " + totalAPagar);

        entrada.close();
    }
}