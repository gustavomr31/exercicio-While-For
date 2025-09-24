// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int contadorSemObesidade = 0;
        int i = 1;
        while (i <= 10) {
            System.out.println("\n Pessoa " + i + " ");

            double peso;
            double altura;
            do {
                System.out.print("Digite o peso (em kg, deve ser maior que 0): ");
                peso = scanner.nextDouble();
            } while (peso <= 0);
            do {
                System.out.print("Digite a altura (em metros, deve ser maior que 0): ");
                altura = scanner.nextDouble();
            } while (altura <= 0);
            double imc = peso / (altura * altura);
            System.out.printf("O IMC desta pessoa é: %.2f\n", imc);
            if (imc >= 18.5 && imc <= 24.9) {
                contadorSemObesidade++;
            }

            i++;
        }

        System.out.println("\n--- Resultado ---");
        System.out.println("O número de pessoas com IMC entre 18.5 e 24.9 é: " + contadorSemObesidade);
    }
}
