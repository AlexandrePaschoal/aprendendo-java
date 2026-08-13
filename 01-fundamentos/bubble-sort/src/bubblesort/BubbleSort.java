package bubblesort;

import java.util.Arrays;

    public class BubbleSort {

        public static void main(String[] args) {
            int[] numeros = {8, 3, 5, 1, 9, 2, 7, 4, 6};

            System.out.println("Vetor original:");
            System.out.println(Arrays.toString(numeros));

            for (int i = 0; i < numeros.length - 1; i++) {
                for (int j = 0; j < numeros.length - 1 - i; j++) {

                    if (numeros[j] > numeros[j + 1]) {
                        int temporario = numeros[j];

                        numeros[j] = numeros[j + 1];
                        numeros[j + 1] = temporario;
                    }
                }
            }

            System.out.println("\nVetor ordenado:");
            System.out.println(Arrays.toString(numeros));
        }
    }
