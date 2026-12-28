/*
 * O general quer tudo de uma vez!
 * Leia dois números inteiros A e B.
 * Mostre:
 * 1. soma
 * 2. subtração
 * 3. multiplicação
 * 4. divisão inteira
 * 5. resto da divisão
 *
 * Entrada
 * Dois inteiros.
 *
 * Saída
 * Soma = X
 * Subtracao = X
 * Multiplicacao = X
 * Divisao = X
 * Resto = X
 */
import java.util.Scanner;

public class OperacoesDoGeneral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        System.out.println("Soma = " + (A + B));
        System.out.println("Subtracao = " + (A - B));
        System.out.println("Multiplicacao = " + (A * B));
        System.out.println("Divisao = " + (A / B));
        System.out.println("Resto = " + (A % B));
    }
}
