import java.util.Scanner;

public class Exercicios1 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite seu nome:");
        var nome = scanner.nextLine();
        System.out.println("Digite seu ano de nascimento:");
        var nascimento = scanner.nextInt();
        System.out.println("Digite o ano em que está:");
        var ano = scanner.nextInt();
        int idade = ano - nascimento;

        System.out.println("Olá " + nome + ", você tem " + idade + " anos.");


    }
}
