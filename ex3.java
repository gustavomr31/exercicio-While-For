//Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex3 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int num = scanner.nextInt();
        int contador = 1;
        while (contador <= num) {
            System.out.print(contador +" ");
            contador *= 2;
        }

    }

    }
