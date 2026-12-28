/*
 * O comandante esqueceu a senha do cofre.
 * Para abrir, é preciso somar três códigos secretos.
 * Leia três números inteiros e mostre o valor total.
 *
 * Entrada
 * Três números inteiros.
 *
 * Saída
 * A soma dos três valores
 */
import java.util.Scanner;

public class SenhaDoCofre {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();
        System.out.println(A + B + C);
    }
}
