// Gustavo Muniz Ruiz
import java.util.Scanner;
public class for_ex5 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double somaMediasTurma = 0.0;
        int aprovados = 0;
        int reprovados = 0;
        int exame = 0;
        for (int i = 1; i <= 5; i++) {
            System.out.println("\nAluno " + i );
            System.out.print("Digite a primeira nota: ");
            double nota1 = scanner.nextDouble();
            System.out.print("Digite a segunda nota: ");
            double nota2 = scanner.nextDouble();
            double mediaAluno = (nota1 + nota2) / 2;
            System.out.printf("Média do aluno: %.2f\n", mediaAluno);
            somaMediasTurma += mediaAluno;
            if (mediaAluno < 3) {
                System.out.println("REPROVADO");
                reprovados++;
            } else if (mediaAluno >= 6) {
                System.out.println("APROVADO");
                aprovados++;
            } else {
                System.out.println("EXAME");
                exame++;
            }
        }
        double mediaTurma = somaMediasTurma / 6;
        System.out.println("\n--- Resumo da Turma ---");
        System.out.printf("Média da classe: %.2f\n", mediaTurma);
        System.out.println("Total de aprovados: " + aprovados);
        System.out.println("Total de exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
    }
}

