import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private int id;
    private Usuario usuario;
    private StatusPedido status;
    private Usuario usuarioResponsavel;
    private List<ItemPedido> itens = new ArrayList<>();

    Pedido(int id, Usuario usuarioResponsavel) {
        this.id = id;
        this.usuarioResponsavel = usuarioResponsavel;
        this.status = StatusPedido.ABERTO;
    }
    public String toString() {
        return "ID: " + id + "; NOME:" + usuario + ";";
    }

    public boolean adicionarItem(Produto produto, int quantidade) {
        if (status == StatusPedido.ABERTO) {
            if (quantidade > 0) {
                ItemPedido mercadoria = new ItemPedido(produto, quantidade);
                itens.add(mercadoria);
                return true;
            }
        }
        return false;
    }

    public double calcularTotal() {
        double total = 0;
        for (ItemPedido c : itens) {
            total += c.calcularSubtotal();
        }
        return total;
    }

    public boolean fecharPedido() { // VERIFICA SE EXISTE ITENS DENTRO PEDIDO!
        if (itens.isEmpty()) {
            return false;
        }
        this.status = StatusPedido.FECHADO;
        return true;
    }

    public void cancelarPedido() {
        this.status = StatusPedido.CANCELADO;
    }

    public int getId() {
        return id;
    }

    public StatusPedido getStatus() {
        return status;
    }
}