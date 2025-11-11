import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Quantos produtos você deseja cadastrar? ");
        int quantidade = sc.nextInt();
        sc.nextLine();

        Produto[] produtos = new Produto[quantidade];


        for (int i = 0; i < quantidade; i++) {
            System.out.println("Produto " + (i + 1) + ": ");
            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Preço: ");
            double preco = sc.nextDouble();
            sc.nextLine();

            produtos[i] = new Produto(nome, preco);
        }

        System.out.println("\n=== PRODUTOS CADASTRADOS ===");
        for (Produto p : produtos) {
            p.imprimirInformacoes();
        }

        Produto maisCaro = produtos[0];
        for (Produto p : produtos) {
            if (p.getPreco() > maisCaro.getPreco()) {
                maisCaro = p;
            }
        }

        System.out.println("=== Produto mais caro ===" + maisCaro.getNome() + " | Preço: " + maisCaro.getPreco());

        sc.close();
    }
}