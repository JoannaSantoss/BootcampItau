import java.util.Scanner;

/* Operadores lógicos.
= recebe.
== igual.
=== estritamente igual.
!= diferente.
> maior que.
>= maior igual a.
< menor.
<= menor igual a. 
true || false = true, || precisa que um somente seja verdadeiro.
true && true = true, && precisa que tudo seja verdadeiro.*/

/*
public class Aula3 {

public static void main(String[] args) {
    var scanner = new Scanner(System.in);
    System.out.println("Quanto é 2+2?");
    var resultado = scanner.nextInt();
    var right = resultado == 4;
    System.out.printf("O resultado é 4. você acertou? %s", resultado == 4);
}
}
*/

public class Aula3 {
    public static void main(String[] args) {

        System.out.println("Olá, essa é uma tabela simples de operadores lógicos booleanos.  ;)");
        System.out.printf("true || true = true \n");
        System.out.printf("true || false = true \n");
        System.out.printf("false || true = true \n");
        System.out.printf("false || false = false \n");

         System.out.println("-------------------------------------------------------------------------");
        System.out.printf("true && true = true \n");
        System.out.printf("true && false = false \n");
        System.out.printf("false && true = false \n");
        System.out.printf("false && false = false \n");

        System.out.println("-------------------------------------------------------------------------");

        System.out.printf("!true = false \n");
        System.out.printf("!false = true \n");
    } 
}