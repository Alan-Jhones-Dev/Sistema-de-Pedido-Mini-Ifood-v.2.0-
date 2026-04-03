public class ItemPedido {
    private Produto produto;
    private int quantidade;

    ItemPedido(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
        this.produto = produto;
        this.quantidade = quantidade;
    }

    public double calcularSubtotal() {
        return produto.getPreco() * quantidade;
    }

    @Override
    public String toString() {
        return "Total a pagar{" +
                "R$" + calcularSubtotal() +
                '}';
    }
}
