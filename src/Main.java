import java.util.Scanner;

import model.Usuario;
import model.enuns.Setor;
import repository.CadastroUsuario;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CadastroUsuario cadastroUsuario = new CadastroUsuario();

        System.out.println("0 - Para programa \n1 - Cadastrar usuários \n");
        System.out.print("Digite a opção: ");
        int opcao = scanner.nextInt();
        System.out.println();

        while (opcao != 0) {
            switch (opcao) {
                case 1:
                    cadastroUsuario.CadastrarUsuario();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
            System.out.println("0 - Para programa \n1 - Cadastrar usuários \n");
            System.out.print("Digite a opção: ");
            opcao = scanner.nextInt();
        }
    }
}