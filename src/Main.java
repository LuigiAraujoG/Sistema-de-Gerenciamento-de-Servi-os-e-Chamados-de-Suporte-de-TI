import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("0 - Para programa \n1 - Cadastrar usuários");
        System.out.print("Digite a opção: ");
        int opcao = scanner.nextInt();

        while (opcao != 0) {
            switch (opcao) {
                case 1:
                    
                    break;
            }
            System.out.println("0 - Para programa \n1 - Cadastrar usuários");
            System.out.print("Digite a opção: ");
            opcao = scanner.nextInt();
        }
    }
}