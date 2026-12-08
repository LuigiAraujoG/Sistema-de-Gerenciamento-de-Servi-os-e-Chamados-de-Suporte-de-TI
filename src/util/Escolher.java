package util;


public class Escolher {
    ScannerInteiro scannerInteiro = new ScannerInteiro();

    public <T extends Enum<T>> T escolherEnum(Class<T> tipoEnum, String titulo) {
        T[] valores = tipoEnum.getEnumConstants();

        while (true) {
            System.out.println("\n" + titulo);
            for (int i = 0; i < valores.length; i++) {
                System.out.println((i + 1) + " - " + valores[i]);
            }

            int escolha = scannerInteiro.lerInteiro("Escolha uma opção: ");
            if (escolha >= 1 && escolha <= valores.length) {
                return valores[escolha - 1];
            }

            System.out.println("Opção inválida. Digite um número entre 1 e " + valores.length + ".");
        }
    }
}
