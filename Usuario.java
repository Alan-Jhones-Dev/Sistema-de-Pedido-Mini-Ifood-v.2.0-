public class Usuario {
    private int id;
    private String nome;
    private String login;
    private String senha;

    Usuario(int id, String nome, String login, String senha) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public boolean autenticar(String login, String senha) { // VALIDAÇÃO DO LOGIN E SENHA DO USUÁRIO
        if (login.equalsIgnoreCase(this.login) && senha.equalsIgnoreCase(this.senha)) {
            return true;
        } else {
            return false;
        }
    }
}
