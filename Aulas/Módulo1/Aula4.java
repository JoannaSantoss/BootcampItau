import java.util.Scanner;

public class Aula4 {
   public static void main(String[] args) {
     var scanner = new Scanner(System.in);
     System.out.println("Digite o primeiro número:");
     var valor1 = scanner.nextInt();
     System.out.println("Digite o segundo número:");
     var valor2 = scanner.nextInt();
     var resultado = valor1 + valor2;
     System.out.println(valor1 + "+" + valor2 + "=" + resultado);

      System.out.println("A raíz de " + resultado + " é " + Math.sqrt(resultado));

   }   
}
