// Gustavo Muniz Ruiz

import java.util.Scanner;
public class ex2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int pares = 0;
        int impares = 0;
        int contador = 1;

        System.out.println("Digite 10 números inteiros:");
        while (contador <= 10) {
            System.out.println("Numero " + contador + ": ");
            int num = scanner.nextInt();

            if (num % 2 == 0) {
                pares++;
            } else {
                impares++;

            }
            contador++;
        }
        System.out.println("a quantidade de numeros pares é:" +pares);
        System.out.println("a quantidade de numeros impares é:" +impares);
        }


    }



