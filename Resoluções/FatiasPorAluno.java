/*
 * Após o treino, a equipe pediu pizza.
 * Leia dois números inteiros:
 * 1. quantidade de fatias
 * 2. quantidade de alunos
 * Mostre quantas fatias cada aluno recebe (divisão inteira).
 *
 * Entrada
 * Dois inteiros.
 *
 * Saída
 * Quantidade de fatias por aluno.
 */
import java.util.Scanner;

public class FatiasPorAluno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fatias = sc.nextInt();
        int alunos = sc.nextInt();
        System.out.println(fatias / alunos);
    }
}
