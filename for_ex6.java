// Gustavo Muniz Ruiz
import java.util.Scanner;
public class for_ex6 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] votosCandidatos = new int[4];
        int votosNulos = 0;
        int votosBrancos = 0;
        final int TOTAL_ELEITORES = 10;
        for (int i = 1; i <= TOTAL_ELEITORES; i++) {
            System.out.print("Digite o voto do eleitor " + i + " (1-4 para candidato, 5 para nulo, 6 para branco): ");
            int voto = scanner.nextInt();
            switch (voto) {
                case 1:
                case 2:
                case 3:
                case 4:
                    votosCandidatos[voto - 1]++;
                    break;
                case 5:
                    votosNulos++;
                    break;
                case 6:
                    votosBrancos++;
                    break;
                default:
                    System.out.println("Voto inválido. Por favor, vote novamente.");
                    i--;
                    break;
            }
        }
        double percentualNulos = (double) votosNulos / TOTAL_ELEITORES * 100;
        double percentualBrancos = (double) votosBrancos / TOTAL_ELEITORES * 100;
        System.out.println("\n--- Resultado da Eleição ---");
        System.out.println("Total de votos para o Candidato 1: " + votosCandidatos[0]);
        System.out.println("Total de votos para o Candidato 2: " + votosCandidatos[1]);
        System.out.println("Total de votos para o Candidato 3: " + votosCandidatos[2]);
        System.out.println("Total de votos para o Candidato 4: " + votosCandidatos[3]);
        System.out.println("Total de votos nulos: " + votosNulos);
        System.out.println("Total de votos em branco: " + votosBrancos);
        System.out.printf("Percentual de votos nulos: %.2f%%\n", percentualNulos);
        System.out.printf("Percentual de votos em branco: %.2f%%\n", percentualBrancos);
    }
}
