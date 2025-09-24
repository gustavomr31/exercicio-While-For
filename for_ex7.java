// Gustavo Muniz Ruiz
import java.util.Scanner;
public class for_ex7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        final int TOTAL_PESSOAS = 10;
        int contadorMaiores50 = 0;
        double somaAlturas10a20 = 0.0;
        int contadorAlturas10a20 = 0;
        int contadorPesoMenor40 = 0;
        for (int i = 1; i <= TOTAL_PESSOAS; i++) {
            System.out.println("\n Pessoa " + i + " ");
            System.out.print("Digite a idade: ");
            int idade = scanner.nextInt();
            System.out.print("Digite a altura (em metros): ");
            double altura = scanner.nextDouble();
            System.out.print("Digite o peso (em quilos): ");
            double peso = scanner.nextDouble();
            if (idade > 50) {
                contadorMaiores50++;
            }
            if (idade >= 10 && idade <= 20) {
                somaAlturas10a20 += altura;
                contadorAlturas10a20++;
            }
            if (peso < 40) {
                contadorPesoMenor40++;
            }
        }
        System.out.println("\n Resultados ");
        System.out.println("A quantidade de pessoas maiores de 50 anos é: " + contadorMaiores50);
        if (contadorAlturas10a20 > 0) {
            double mediaAlturas = somaAlturas10a20 / contadorAlturas10a20;
            System.out.printf("A média das alturas das pessoas entre 10 e 20 anos é: %.2f metros\n", mediaAlturas);
        } else {
            System.out.println("Não foram encontradas pessoas com idade entre 10 e 20 anos.");
        }
        double porcentagemPeso = (double) contadorPesoMenor40 / TOTAL_PESSOAS * 100;
        System.out.printf("A porcentagem de pessoas com peso inferior a 40 kg é: %.2f%%\n", porcentagemPeso);
    }
}