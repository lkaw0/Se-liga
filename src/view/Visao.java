package view;

import java.util.Scanner;

/** Entrada e saída simples pelo console. */
public final class Visao {
    private static final Scanner ENTRADA = new Scanner(System.in);

    private Visao() {
        // Classe utilitária: não deve ser instanciada.
    }

    public static String lerDados(String mensagem) {
        System.out.print(mensagem);
        return ENTRADA.nextLine();
    }

    public static void escreverDados(String mensagem) {
        System.out.println(mensagem);
    }
}
