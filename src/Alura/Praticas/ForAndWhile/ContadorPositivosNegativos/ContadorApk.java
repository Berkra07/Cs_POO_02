package Alura.Praticas.ForAndWhile.ContadorPositivosNegativos;

import java.util.Scanner;

public class ContadorApk {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numerosPositivos = 0;
        int numerosNegativos = 0;


        try {


            while (true) {
                System.out.println("Digite um numero");
                String entrada = sc.nextLine();

                if (entrada.equals("fim")) {
                    break;
                }

                int numeroDigitado = Integer.parseInt(entrada);

                if (numeroDigitado < 0) {
                    numerosNegativos++;
                } else {
                    numerosPositivos++;
                }
            }
        }catch (NumberFormatException n){
            System.out.println("Entrada não aceita, tente novamente");
        }

        System.out.println("numero positivo = " + numerosPositivos);
        System.out.println("numero negativo = " + numerosNegativos);
    }
}
