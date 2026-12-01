import java.util.Scanner;

public class Aula6 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var idade = scanner.next().equalsIgnoreCase("s");

        System.out.println("você tem 18 ou mais? s/n");

        if(idade == true) {
            
        System.out.println("você pode dirigir");

        }

        else {
            
        System.out.println("você não pode dirigir.");
        }

    }
}