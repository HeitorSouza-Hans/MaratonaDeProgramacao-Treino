/*
 * Todo inteiro positivo pode ser escrito como um produto de potências de primos. Por
 * exemplo, 252 = 2² × 3² × 7. Um inteiro é despojado se pode ser escrito como um produto
 * de dois ou mais primos distintos, sem repetição. Por exemplo, 6 = 2 × 3 e 14 = 2 × 7
 * são despojados, mas 28 = 2² × 7, 1, 17 não são despojados.
 *
 * Entrada
 * A entrada consiste de uma única linha que contém um inteiro N (1 ≤ N ≤ 10¹²).
 *
 * Saída
 * Seu programa deve produzir uma única linha com um inteiro representando o número de
 * divisores despojados de N.
 */
import java.util.Scanner;

public class NumerosDespojados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long N = sc.nextLong();
        int k = 0;

        for (long p = 2; p * p <= N; p++) {
            if (N % p == 0) {
                k++;
                while (N % p == 0) {
                    N /= p;
                }
            }
        }

        if (N > 1) {
            k++;
        }

        System.out.println((1L << k) - k - 1);
    }
}
