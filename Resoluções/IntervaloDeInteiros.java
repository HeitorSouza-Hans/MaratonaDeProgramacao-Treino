/*
 * Durante sua viagem de casa até o trabalho, o Prof. Danilo gosta de se desafiar com
 * cálculos mentais envolvendo números inteiros. Como não pode utilizar o computador
 * durante o trajeto, ele precisa de ajuda para verificar se seus resultados estão
 * corretos.
 * Dado dois números inteiros, seu objetivo é determinar a quantidade de números inteiros
 * consecutivos entre eles, incluindo os próprios valores informados.
 *
 * Entrada
 * A entrada contém dois números inteiros A e B, representando o intervalo.
 *
 * Saída
 * Imprima um único número inteiro representando a quantidade de números inteiros
 * consecutivos entre A e B, incluindo ambos.
 */
import java.util.Scanner;

public class IntervaloDeInteiros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        System.out.println(Math.abs(A - B) + 1);
    }
}
