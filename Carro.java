public class Carro {

    private final String nome;
    private final int ano;
    private final double preco;

    public Carro(String nome, int ano, double preco) {
        this.nome = nome;
        this.ano = ano;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public int getAno() {
        return ano;
    }

    public double getPreco() {
        return preco;
    }
}
