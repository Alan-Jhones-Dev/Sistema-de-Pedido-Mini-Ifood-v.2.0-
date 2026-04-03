public class Produto {
    private int id;
    private String nome;
    private double preco;

    Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public String toString() {
        return "Nome: " + nome + "; Preço:" + preco + ";";
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
}
