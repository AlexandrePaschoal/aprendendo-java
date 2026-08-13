package calculomedia;

import java.util.Scanner;

public class CalculoMedia {

    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        double n1, n2, media;
        System.out.println("Digite a primeira nota:");
        n1 = s.nextDouble();
        System.out.println("Digite a Segunda nota:");
        n2 = s.nextDouble();
        System.out.println("Sua média é: " + (n1 + n2) / 2);
        s.close();
        media = (n1 + n2) / 2;
        if (media >= 7) {
            System.out.println("Aprovado");
        } else {
            System.out.println("Reprovado");

        }
    }
}
