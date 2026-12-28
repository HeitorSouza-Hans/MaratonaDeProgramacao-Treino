/*
 * Após uma semana intensa de preparação, três alunos foram selecionados para participar
 * do treinamento especial do projeto SentaPua.
 * Durante o desafio, cada aluno realizou uma etapa diferente:
 * o primeiro ficou responsável pela corrida tática;
 * o segundo realizou a prova de flexões;
 * o terceiro enfrentou o circuito de obstáculos.
 * Cada etapa levou uma certa quantidade de minutos para ser concluída.
 * Sua missão é ajudar o comandante a analisar o desempenho da equipe.
 * Leia os três tempos gastos e informe:
 * o tempo total utilizado nas três etapas;
 * o tempo médio gasto por etapa (considerando divisão inteira).
 *
 * Entrada
 * Três números inteiros representando os tempos, em minutos, de cada etapa.
 *
 * Saída
 * Total = X
 * Media = Y
 */
import java.util.Scanner;

public class TreinamentoSentaPua {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        int total = A + B + C;
        System.out.println("Total = " + total);
        System.out.println("Media = " + total / 3);
    }
}
