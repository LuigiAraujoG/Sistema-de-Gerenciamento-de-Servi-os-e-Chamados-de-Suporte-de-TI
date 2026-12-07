import java.util.Scanner;

import model.Usuario;
import model.enuns.Setor;
import service.UsuarioService;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UsuarioService usuarioService = new UsuarioService();

        System.out.println("0 - Para programa \n1 - Cadastrar usuários");
        System.out.print("Digite a opção: ");
        int opcao = scanner.nextInt();

        while (opcao != 0) {
            switch (opcao) {
                case 1:
                    usuarioService.CadastrarUsuario();
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
            System.out.println("0 - Para programa \n1 - Cadastrar usuários");
            System.out.print("Digite a opção: ");
            opcao = scanner.nextInt();
        }
    }
}