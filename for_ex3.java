// Gustavo Muniz Ruiz
import java.util.Scanner;
public class for_ex3 {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        System.out.println("informe um numero:");
        int num =  entrada.nextInt();
        for ( int seq = 1; seq <= num; seq++){
            System.out.println(seq);
        }

    }
}
