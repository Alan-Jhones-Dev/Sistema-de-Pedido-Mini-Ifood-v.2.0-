public class Cliente {

    private int id;
    private String nome;

    Cliente(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public String toString() {
        return nome;
    }

    public String getNome() {
        return nome;
    }
}