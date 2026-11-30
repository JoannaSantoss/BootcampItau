import java.util.Scanner;

public class Exercicios3 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o tamanho em centímetros da base do retângulo: \n");
        var base = scanner.nextInt();
        System.out.println("Digite o tamanho em centímetros da altura do retângulo: \n");
        var altura = scanner.nextInt();

        var area = base * altura;
        System.out.println("O retângulo tem " + area + " centímetros de área. \n") ;
    }
    
}
