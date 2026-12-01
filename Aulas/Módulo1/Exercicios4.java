import java.util.Scanner;

public class Exercicios4 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro nome: \n");
        var nome1 = scanner.nextLine();
        System.out.println("Digite a primeira idade: \n");
        var idade1 = scanner.nextInt();
        
        var scanner2 = new Scanner(System.in);
        System.out.println("Digite o segundo nome: \n");
        var nome2 = scanner2.nextLine();
        System.out.println("Digite a segunda idade: \n");
        var idade2 = scanner2.nextInt();

        if (idade1 >= idade2) {
        var dif = idade1 - idade2;
        System.out.println(" há " + dif + " ano/anos de diferença entre " + nome1 + " e " + nome2) ;
        }
        if (idade2 >= idade1) {
        var dif = idade2 - idade1;
        System.out.println(" há " + dif + " ano/anos de diferença entre " + nome2 + " e " + nome1) ;
      }
    }
    
}
