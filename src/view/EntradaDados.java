package view;

import java.util.Scanner;

public class EntradaDados {

    public static Scanner sc = new Scanner(System.in);

    public static String lerTexto(String mensagem) {
        System.out.println(mensagem);
        return sc.nextLine();
    }

    public static Integer lerInteiro(String mensagem) {
        System.out.println(mensagem);
        int inteiro = sc.nextInt();
        sc.nextLine();
        return inteiro;
    }

    public static Double lerDouble(String mensagem) {
        System.out.println(mensagem);
        Double doubleValue = sc.nextDouble();
        sc.nextLine();
        return doubleValue;
    }

    public static Character lerChar(String mensagem){
        System.out.println(mensagem);
        char escolha = sc.next().charAt(0);
        sc.nextLine();
        return escolha;
    }
}
