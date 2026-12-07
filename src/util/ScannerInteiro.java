package util;

import java.util.Scanner;

public class ScannerInteiro {
    Scanner scanner = new Scanner(System.in);
    public int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite apenas números.");
            }
        }
}}
