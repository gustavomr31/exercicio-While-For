// Gustavo Muniz Ruiz
import java.util.Scanner;
public class ex9 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double totalPedido = 0.0;
        int codigo;
        int quantidade;

        System.out.println("Bem-vindo à Lanchonete");
        while (true) {
            exibirCardapio();

            System.out.print("Digite o código do produto (ou 0 para finalizar o pedido): ");
            codigo = scanner.nextInt();

            if (codigo == 0) {
                break;
            }

            double precoUnitario;

            switch (codigo) {
                case 100:
                    precoUnitario = 1.20;
                    break;
                case 101:
                    precoUnitario = 1.30;
                    break;
                case 102:
                    precoUnitario = 1.50;
                    break;
                case 103:
                    precoUnitario = 1.20;
                    break;
                case 104:
                    precoUnitario = 1.30;
                    break;
                case 105:
                    precoUnitario = 1.00;
                    break;
                default:
                    System.out.println("Código inválido! Por favor, digite um código válido do cardápio.");
                    continue;
            }

            System.out.print("Digite a quantidade desejada: ");
            quantidade = scanner.nextInt();

            totalPedido += precoUnitario * quantidade;
            System.out.printf("Item adicionado. Total parcial: R$ %.2f\n", totalPedido);
        }

        System.out.println("\n--- Resumo do Pedido ---");
        System.out.printf("Valor total a pagar: R$ %.2f\n", totalPedido);
        System.out.println("Obrigado por seu pedido!");

        scanner.close();
    }

    public static void exibirCardapio() {
        System.out.println("\n          Cardápio \n");
        System.out.println("Código | Produto           | Preço");
        System.out.println("\n");
        System.out.println("100    | Cachorro quente   | 1,20");
        System.out.println("101    | Bauru Simples     | 1,30");
        System.out.println("102    | Bauru com ovo     | 1,50");
        System.out.println("103    | Hambúrguer        | 1,20");
        System.out.println("104    | Cheeseburguer     | 1,30");
        System.out.println("105    | Refrigerante      | 1,00");
        System.out.println("\n");
    }
}

