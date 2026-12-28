/*
 * O IFS - Lagarto convocou todos os alunos interessados para participar da Maratona de
 * Programação. O objetivo é fortalecer o treinamento da equipe e ajudar o instituto a se
 * tornar uma grande referência em programação em Sergipe.
 * Para organizar os encontros, a coordenação precisa preparar as salas onde acontecerão
 * os treinamentos. Sua tarefa é ajudar a calcular a área de uma sala de aula, a partir de
 * suas dimensões.
 * Dado o comprimento e a largura de uma sala, calcule a sua área.
 * A área de uma sala retangular é dada por: area = comprimento × largura
 *
 * Limites
 * 1 ≤ C ≤ 1000
 * 1 ≤ L ≤ 1000
 */
import java.util.Scanner;

public class AreaDaSala {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int C = sc.nextInt();
        int L = sc.nextInt();
        System.out.println(C * L);
    }
}
