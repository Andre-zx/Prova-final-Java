package Main;
import java.util.Scanner;

public class Senha_22 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        int senha = 9999;

        System.out.println("Digite o código de usuário:");
        int cdUsuario = entrada.nextInt();

        if (cdUsuario != 1234) {

            System.out.println("Usuário inválido!");

        } else {

            System.out.println("Digite a senha:");
            int senha1 = entrada.nextInt();

            if (senha1 != senha) {
                System.out.println("Senha incorreta");
            } else {
                System.out.println("Acesso permitido");
            }
        }

        entrada.close();
    }
}