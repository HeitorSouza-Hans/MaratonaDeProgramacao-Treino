/*
 * Continuando o problema anterior... ninguém gosta de desperdício.
 * Leia:
 * 1. quantidade de fatias
 * 2. quantidade de alunos
 * Mostre quantas fatias sobraram.
 *
 * Entrada
 * Dois inteiros.
 *
 * Saída
 * Resto da divisão.
 */
import java.util.Scanner;

public class FatiasQueSobraram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fatias = sc.nextInt();
        int alunos = sc.nextInt();
        System.out.println(fatias % alunos);
    }
}
