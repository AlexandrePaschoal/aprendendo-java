package matrizes;
import java.util.Scanner;

public class AnaliseMatriz {

    public static void main(String[] args) {
        int numero[][] = new int[2][3];
        Double soma = 0.0;
        Double Media = 0.0;
        Scanner s = new Scanner(System.in);//Coloca o Scanner para trabalhar independente do atributo(em qualquer um)
        for (int l=0; l< numero.length;l++) {//l para linha e c para coluna da matriz
            for (int c=0; c< numero[l].length;c++) {
                System.out.println("Digite o numero");
                numero[l][c] = s.nextInt();//s.nextInt para setar o s(Scanner) para os atributos inteiros(neste caso a matriz)
                soma = soma + numero[l][c];
            }
        }
        for (int l=0; l< numero.length;l++) {
            for (int c=0; c< numero[l].length;c++) {
                if ((numero[l][c] % 2) == 0 ) {
                    System.out.println(numero[l][c] +"  é par");
                    System.out.println("Posição - Linha " + l + " Coluna - "+ c);
                }
            }
        }
        int menorvalor = 999999;
        for (int l=0; l< numero.length;l++) {
            for (int c=0; c< numero[l].length;c++) {
                if ((numero[l][c] < menorvalor)) {
                    menorvalor = numero[l][c];
                }
            }
            System.out.println("Menor valor " + menorvalor);
            Media = soma/6;
            System.out.println("Média " + Media);
        }
        for (int l=0; l< numero.length;l++) {
            for (int c=0; c< numero[l].length;c++) {
                if (numero[l][c] > Media) {
                    System.out.println("Maior que a média " + numero[l][c]);
                    s.close();//para fechar o Scanner
                }
            }
        }
    }
}
