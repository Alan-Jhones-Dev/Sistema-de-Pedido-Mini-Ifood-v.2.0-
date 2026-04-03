import java.util.ArrayList;
import java.util.List;

public class SistemaPedido {
    private List<Pedido> listaPedido = new ArrayList<>();
    private List<Produto> listaProduto = new ArrayList<>();
    private List<Usuario> listaUsuario = new ArrayList<>();
    private Usuario usuarioLogado;

    public void cadastrarUsuario(Usuario usuario) {
        listaUsuario.add(usuario);
    }

    public boolean cadastrarProduto(Produto produto) {
        if (usuarioLogado == null) {
            return false;
        }
        listaProduto.add(produto);
        return true;
    }

    public boolean login(String login, String senha) {
        for (Usuario u : listaUsuario) {
            if (u.autenticar(login, senha)) {
                usuarioLogado = u;
                return true;
            }
        }
        return false;
    }

    public boolean logout() {
        if (usuarioLogado == null) {
            return false;
        }
        usuarioLogado = null;
        return true;
    }

    public boolean criarPedido(String nomeUsuario) {
        if (usuarioLogado == null) {
            return false;
        }
        Usuario usuarioValidacao = null;
        for (Usuario u : listaUsuario) {
            if (u.getNome().equalsIgnoreCase(nomeUsuario)) {
                usuarioValidacao = u;
            }
        }
        if (usuarioValidacao == null) {
            return false;
        }
        int id = listaPedido.size() + 1;
        Pedido novoPedido = new Pedido(id, usuarioLogado);
        listaPedido.add(novoPedido);
        return true;

    }

    public Produto buscarProdutoPorNome(String nome) {
        Produto encontrarProduto = null;
        for (Produto p : listaProduto) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                encontrarProduto = p;
                break;
            }
        }
        if (encontrarProduto == null) {
            System.out.println("Produto não encontrado");
        }

        return encontrarProduto;
    }

    public Pedido buscarPorIdPedido(int id) {
        Pedido encotrarPedido = null;
        for (Pedido p : listaPedido) {
            if (p.getId() == id) {
                encotrarPedido = p;
            }
        }
        if (encotrarPedido == null) {
            System.out.println("Pedido não foi encontrado!");
        }

        return encotrarPedido;
    }

    public void listaProdutos() {
        for (Produto p : listaProduto) {
            System.out.println(p);
        }
    }

    public void listaPedidos() {
        for (Pedido p : listaPedido) {
            System.out.println(p);
        }
    }
}