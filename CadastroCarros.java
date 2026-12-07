import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class CadastroCarros {

    private static final int LIMITE_CARROS = 50;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberFormat moeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

        // Vetor com capacidade fixa para 50 carros
        Carro[] carros = new Carro[LIMITE_CARROS];

        int quantidade = lerQuantidade(scanner);

        // Cadastro: cada posição do vetor recebe um objeto Carro
        for (int i = 0; i < quantidade; i++) {
            System.out.println("\n--- Carro " + (i + 1) + " de " + quantidade + " ---");

            System.out.print("Nome do modelo: ");
            String nome = scanner.nextLine().trim();

            int ano = lerInteiro(scanner, "Ano de fabricação: ");
            double preco = lerPreco(scanner, "Preço (ex: 85000,00): ");

            carros[i] = new Carro(nome, ano, preco);
        }

        // Resumo: percorre apenas as posições preenchidas (0 até quantidade - 1)
        System.out.println("\n===== CARROS CADASTRADOS =====");
        double somaPrecos = 0;
        for (int i = 0; i < quantidade; i++) {
            System.out.println((i + 1) + ". " + carros[i].getNome());
            somaPrecos += carros[i].getPreco();
        }

        System.out.println("\nTotal de carros criados: " + quantidade);
        System.out.println("Soma dos preços: " + moeda.format(somaPrecos));

        scanner.close();
    }

    // Repete a pergunta até o usuário informar um valor entre 1 e 50
    private static int lerQuantidade(Scanner scanner) {
        int quantidade;
        do {
            quantidade = lerInteiro(scanner, "Quantos carros deseja cadastrar? (1 a " + LIMITE_CARROS + "): ");
            if (quantidade < 1 || quantidade > LIMITE_CARROS) {
                System.out.println("Quantidade inválida. O limite é de " + LIMITE_CARROS + " carros.");
            }
        } while (quantidade < 1 || quantidade > LIMITE_CARROS);
        return quantidade;
    }

    // Lê sempre com nextLine() para evitar o problema do "enter" que sobra no buffer
    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    // Aceita tanto "85000,50" quanto "85000.50"
    private static double lerPreco(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                double preco = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                if (preco >= 0) {
                    return preco;
                }
                System.out.println("O preço não pode ser negativo.");
            } catch (NumberFormatException e) {
                System.out.println("Digite um preço válido.");
            }
        }
    }
}
