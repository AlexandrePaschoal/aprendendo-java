package vetores;

import java.util.Scanner;

public class VetorNotas {

    public static void main(String[] args) {
        double notas[] = new double[10];
        Scanner s = new Scanner(System.in);
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a nota: ");
            notas[i] = s.nextDouble();
        }
        System.out.println("Notas > 7.5");
        for (int i = 0; i < notas.length; i++) {
            if (notas[i] > 7.5)
                System.out.println(notas[i]);
        }
    }
}
