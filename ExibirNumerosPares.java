package Main;
import java.util.Scanner;

public class ExibirNumerosPares {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite um número inteiro: ");
            int n = entrada.nextInt();

            if (n % 2 == 0) {
                System.out.println("Número par: " + n);
            }
        }

        entrada.close();
    }
}