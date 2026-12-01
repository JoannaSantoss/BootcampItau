import java.util.Scanner;

public class Aula5 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite um número:");
        var valor = scanner.nextInt();
        var binario = Integer.toBinaryString(valor);

        System.out.println(+ valor + " em binário é "+ binario);
    }
    
}
