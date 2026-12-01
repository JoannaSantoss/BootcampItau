import java.util.Scanner;

public class Exercicios2 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o tamanho em centímetros de um dos lados do quadrado: \n");
        var tamanho = scanner.nextInt();
        var area = tamanho * tamanho;

        System.out.println("O quadrado tem " + area + " centímetros de área.") ;

    }
    
}
