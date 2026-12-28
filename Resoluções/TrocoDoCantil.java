/*
 * Um aluno comprou um cantil novo e pagou com dinheiro a mais.
 * Leia o valor do produto e o valor pago.
 * Mostre quanto deve receber de troco.
 *
 * Entrada
 * Dois números inteiros: A e B
 *
 * Saída
 * Valor do troco.
 *
 * Obs.: Não esqueça do pular linha
 */
import java.util.Scanner;

public class TrocoDoCantil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        System.out.println(B - A);
    }
}
