// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        for (int i = 1; i <= 5; i++) {
            System.out.println("\n Aluno " + i + " ");
            double nota1;
            double nota2;
            do {
                System.out.print("Digite a primeira nota (entre 0 e 10): ");
                nota1 = scanner.nextDouble();
                if (nota1 < 0 || nota1 > 10) {
                    System.out.println("Nota inválida! Por favor, digite um valor entre 0 e 10.");
                }
            } while (nota1 < 0 || nota1 > 10);
            do {
                System.out.print("Digite a segunda nota (entre 0 e 10): ");
                nota2 = scanner.nextDouble();
                if (nota2 < 0 || nota2 > 10) {
                    System.out.println("Nota inválida! Por favor, digite um valor entre 0 e 10.");
                }
            } while (nota2 < 0 || nota2 > 10);
            double media = (nota1 + nota2) / 2;
            System.out.printf("A média do aluno %d é: %.2f\n", i, media);
        }
    }
}

