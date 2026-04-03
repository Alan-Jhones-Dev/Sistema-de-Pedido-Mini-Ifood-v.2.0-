public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);
    SistemaPedido McDonalds = new SistemaPedido();
    int opcao = -1;
    int idUsuario = 0;
    int idProduto = 0;

    while (opcao != 0) {
        try {
            System.out.println("MENU:");
            System.out.println("");
            System.out.println("1 - CADASTRAR USUÁRIO.");
            System.out.println("2 - LOGIN.");
            System.out.println("3 - CADASTRAR PRODUTO.");
            System.out.println("4 - CRIAR PEDIDO.");
            System.out.println("5 - ADICIONAR ITEM AO PEDIDO.");
            System.out.println("6 - FECHAR PEDIDO.");
            System.out.println("7 - CANCELAR PEDIDO.");
            System.out.println("8 - MOSTRAR TOTAL DO PEDIDO");
            System.out.println("9 - LOGOUT");
            System.out.println("0 - FECHAR PROGRAMA");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    idUsuario += 1;
                    System.out.println("Qual o nome do usuário?");
                    String nomeUsuario = teclado.nextLine();
                    System.out.println("Cadastre o seu login e senha!");
                    System.out.println("Login:");
                    String cadastroLogin = teclado.nextLine();
                    System.out.println("Senha:");
                    String cadastroSenha = teclado.nextLine();
                    Usuario user1 = new Usuario(idUsuario, nomeUsuario, cadastroLogin, cadastroSenha);
                    McDonalds.cadastrarUsuario(user1);
                    System.out.println("Cadastro realizado com sucesso!");
                    continue;

                case 2:
                    System.out.println("Login:");
                    String login = teclado.nextLine();
                    System.out.println("Senha:");
                    String senha = teclado.nextLine();
                    if (McDonalds.login(login, senha)) {
                        System.out.println("Login realizado com sucesso!");
                    } else {
                        System.out.println("Login ou senha incorreto. Lembre-se de cadastrar usuario para realizar o login com sucesso!");
                    }
                    continue;

                case 3:
                    idProduto += 1;
                    System.out.println("Nome do produto:");
                    String nomeProduto = teclado.nextLine();
                    System.out.println("Preço do produto:");
                    int precoProduto = teclado.nextInt();
                    Produto prod1 = new Produto(idProduto, nomeProduto, precoProduto);
                    if (McDonalds.cadastrarProduto(prod1)) {
                        System.out.println("Produto cadastrado com sucesso!");
                    } else {
                        System.out.println(" ERROR: Precisa está logado para cadastrar produtos.");
                    }
                    continue;

                case 4:
                    System.out.println("Nome do usuario logado?");
                    String validarUsuario = teclado.nextLine();
                    if (McDonalds.criarPedido(validarUsuario)) {
                        System.out.println("Pedido criado com sucesso!");
                    } else {
                        System.out.println("ERRO: login não efetuado ou usuário não encontrado!");
                    }
                    continue;

                case 5:
                    McDonalds.listaPedidos();
                    System.out.println("ID do pedido que deseja adicionar itens!");
                    int idPedido = teclado.nextInt();
                    teclado.nextLine();
                    McDonalds.listaProdutos();
                    System.out.println("Produto que deseja adicionar:");
                    String adicionarNomeProduto = teclado.nextLine();
                    System.out.println("Quantidade desejada:");
                    int quantidadeProduto = teclado.nextInt();
                    if (McDonalds.buscarPorIdPedido(idPedido) == null || McDonalds.buscarPorIdPedido(idPedido).getStatus().equals(StatusPedido.FECHADO) || McDonalds.buscarPorIdPedido(idPedido).getStatus().equals(StatusPedido.CANCELADO) || McDonalds.buscarProdutoPorNome(adicionarNomeProduto) == null) {
                        System.out.println("ERROR: Verifique as informações e tente novamente");
                    } else {
                        McDonalds.buscarPorIdPedido(idPedido).adicionarItem(McDonalds.buscarProdutoPorNome(adicionarNomeProduto), quantidadeProduto);
                        System.out.println("Produto adicionado com sucesso!");
                    }
                    continue;

                case 6:
                    McDonalds.listaPedidos();
                    System.out.println("Pedidos fechados não podem mais serem alterados. Deseja continuar?");
                    System.out.println("1. Sim");
                    System.out.println("2. Não");
                    int escolhaFecharPedido = teclado.nextInt();
                    if (escolhaFecharPedido == 1) {
                        System.out.println("ID do pedido que deseja fechar!");
                        int fechandoPedido = teclado.nextInt();
                        if (McDonalds.buscarPorIdPedido(fechandoPedido).fecharPedido()) {
                            System.out.println("Pedido fechado!");
                        } else {
                            System.out.println("Pedido vazio! Precisa adicionar itens para fechar o pedido.");
                        }
                    } else if (escolhaFecharPedido == 2) {
                        continue;
                    }
                    continue;

                case 7:
                    System.out.println("Pedidos cancelados são apagados. Deseja continuar?");
                    System.out.println("1. Sim");
                    System.out.println("2. Não");
                    int escolhaCancelarPedido = teclado.nextInt();
                    if (escolhaCancelarPedido == 1) {
                        System.out.println("ID do pedido que deseja cancelar:");
                        int idCandelarPedido = teclado.nextInt();
                        if (McDonalds.buscarPorIdPedido(idCandelarPedido) == null) {
                            System.out.println("Pedido não encontrado");
                        } else {
                            McDonalds.buscarPorIdPedido(idCandelarPedido).cancelarPedido();
                            System.out.println("Pedido cancelado com sucesso");
                        }
                    } else if (escolhaCancelarPedido == 2) {
                        continue;
                    } else {
                        System.out.println("Escolha inválida");
                    }
                    continue;

                case 8:
                    System.out.println("ID do pedido que deseja ver o total:");
                    int idTotalPedido = teclado.nextInt();
                    System.out.println("Total a pagar:");
                    System.out.println("R$" + McDonalds.buscarPorIdPedido(idTotalPedido).calcularTotal());
                    continue;

                case 9:
                    if (McDonalds.logout()) {
                        System.out.println("Logout realizado com sucesso!");
                    } else {
                        System.out.println("Não existe usuário logado!");
                    }
                    continue;

                case 0:
                    System.out.println("Programa finalizado");
            }

        } catch (InputMismatchException e) {
            System.out.println("Informação inválida. Digite o que se pede");
            teclado.nextLine();
        }
    }
}
