import java.util.Scanner;

public class MenuConsole {
    private HamburgueriaService service;
    private Scanner sc = new Scanner(System.in);

    public MenuConsole(HamburgueriaService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        HamburgueriaService service = new HamburgueriaService();
        MenuConsole menu = new MenuConsole(service);
        menu.carregarDadosIniciais();
        menu.exibirMenu();
    }

    public void carregarDadosIniciais() {
        service.cadastrarCliente(new Cliente(1, "Ana Souza", "51999990001", "Rua das Flores, 10"));
        service.cadastrarCliente(new Cliente(2, "Bruno Lima", "51999990002", "Av. Central, 250"));

        service.cadastrarItem(new Hamburguer(1, "X-Burger", 25.0, "ao ponto", 0));
        service.cadastrarItem(new Hamburguer(2, "X-Bacon", 30.0, "bem passado", 2));
        service.cadastrarItem(new Bebida(3, "Refrigerante Lata", 6.0, 350, true));
        service.cadastrarItem(new Bebida(4, "Suco 500ml", 9.0, 500, true));
        Bebida pausada = new Bebida(5, "Milkshake", 15.0, 400, true);
        pausada.alternarDisponibilidade();
        service.cadastrarItem(pausada);

        Pedido p1 = new Pedido(1, service.buscarClientePorId(1), new EntregaDelivery());
        p1.adicionarItem(service.buscarItemPorId(1), 2);
        p1.adicionarItem(service.buscarItemPorId(3), 2);
        p1.avancarStatus();
        p1.avancarStatus();
        service.registrarPedido(p1);

        Pedido p2 = new Pedido(2, service.buscarClientePorId(2), new RetiradaBalcao());
        p2.adicionarItem(service.buscarItemPorId(2), 1);
        p2.avancarStatus();
        service.registrarPedido(p2);

        Pedido p3 = new Pedido(3, service.buscarClientePorId(1), new EntregaDelivery());
        p3.adicionarItem(service.buscarItemPorId(2), 3);
        service.registrarPedido(p3);

        Pedido p4 = new Pedido(4, service.buscarClientePorId(2), new RetiradaBalcao());
        p4.adicionarItem(service.buscarItemPorId(4), 1);
        p4.cancelar();
        service.registrarPedido(p4);
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n===== HAMBURGUERIA =====");
            System.out.println("1 - Cardápio");
            System.out.println("2 - Clientes");
            System.out.println("3 - Pedidos");
            System.out.println("4 - Relatório de faturamento");
            System.out.println("5 - Relatório de pedidos por status");
            System.out.println("0 - Sair");
            opcao = lerInt("Escolha: ");

            switch (opcao) {
                case 1: submenuCardapio(); break;
                case 2: submenuClientes(); break;
                case 3: submenuPedidos(); break;
                case 4: System.out.println(service.gerarRelatorioFaturamento()); break;
                case 5: System.out.println(service.gerarRelatorioPedidosPorStatus()); break;
                case 0: System.out.println("Encerrando..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void submenuCardapio() {
        int opcao;
        do {
            System.out.println("\n--- CARDÁPIO ---");
            System.out.println("1 - Listar itens");
            System.out.println("2 - Cadastrar hambúrguer");
            System.out.println("3 - Cadastrar bebida");
            System.out.println("4 - Ativar/pausar item");
            System.out.println("5 - Remover item");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");

            switch (opcao) {
                case 1: listarCardapio(); break;
                case 2: cadastrarHamburguer(); break;
                case 3: cadastrarBebida(); break;
                case 4: alternarDisponibilidadeItem(); break;
                case 5: removerItemCardapio(); break;
                case 0: break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void listarCardapio() {
        if (service.getCardapio().isEmpty()) {
            System.out.println("Cardápio vazio.");
            return;
        }
        for (ItemCardapio item : service.getCardapio()) {
            String situacao = item.isDisponivel() ? "disponível" : "PAUSADO";
            System.out.printf("[%d] %s - R$ %.2f (%s)%n",
                    item.getId(), item.getNome(), item.calcularPrecoFinal(), situacao);
        }
    }

    private void cadastrarHamburguer() {
        int id = lerInt("ID: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço base: ");
        String ponto = lerTexto("Ponto da carne: ");
        int adicionais = lerInt("Qtd. de adicionais: ");

        if (nome.trim().isEmpty() || preco <= 0 || ponto.trim().isEmpty() || adicionais < 0) {
            System.out.println("Dados inválidos! Item não cadastrado.");
            return;
        }
        if (service.cadastrarItem(new Hamburguer(id, nome, preco, ponto, adicionais))) {
            System.out.println("Hambúrguer cadastrado com sucesso!");
        } else {
            System.out.println("Já existe um item com esse ID.");
        }
    }

    private void cadastrarBebida() {
        int id = lerInt("ID: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preço base: ");
        int volume = lerInt("Volume (ml): ");
        String resp = lerTexto("Gelada? (s/n): ");
        boolean gelada = resp.equalsIgnoreCase("s");

        if (nome.trim().isEmpty() || preco <= 0 || volume <= 0) {
            System.out.println("Dados inválidos! Item não cadastrado.");
            return;
        }
        if (service.cadastrarItem(new Bebida(id, nome, preco, volume, gelada))) {
            System.out.println("Bebida cadastrada com sucesso!");
        } else {
            System.out.println("Já existe um item com esse ID.");
        }
    }

    private void alternarDisponibilidadeItem() {
        int id = lerInt("ID do item: ");
        ItemCardapio item = service.buscarItemPorId(id);
        if (item == null) {
            System.out.println("Item não encontrado.");
            return;
        }
        item.alternarDisponibilidade();
        System.out.println(item.getNome() + (item.isDisponivel() ? " agora está disponível." : " foi pausado."));
    }

    private void removerItemCardapio() {
        int id = lerInt("ID do item: ");
        if (service.removerItem(id)) {
            System.out.println("Item removido!");
        } else if (service.buscarItemPorId(id) == null) {
            System.out.println("Item não encontrado.");
        } else {
            System.out.println("Não foi possível remover: o item já está em um pedido. Use a opção de pausar o item.");
        }
    }

    private void submenuClientes() {
        int opcao;
        do {
            System.out.println("\n--- CLIENTES ---");
            System.out.println("1 - Listar clientes");
            System.out.println("2 - Cadastrar cliente");
            System.out.println("3 - Remover cliente");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");

            switch (opcao) {
                case 1:
                    for (Cliente c : service.getClientes()) {
                        System.out.printf("[%d] %s - %s - %s%n",
                                c.getId(), c.getNome(), c.getTelefone(), c.getEndereco());
                    }
                    break;
                case 2:
                    int id = lerInt("ID: ");
                    String nome = lerTexto("Nome: ");
                    String tel = lerTexto("Telefone: ");
                    String end = lerTexto("Endereço: ");
                    if (nome.trim().isEmpty() || tel.trim().isEmpty()) {
                        System.out.println("Nome e telefone são obrigatórios.");
                    } else if (service.cadastrarCliente(new Cliente(id, nome, tel, end))) {
                        System.out.println("Cliente cadastrado!");
                    } else {
                        System.out.println("Já existe um cliente com esse ID.");
                    }
                    break;
                case 3:
                    if (service.removerCliente(lerInt("ID do cliente: "))) {
                        System.out.println("Cliente removido!");
                    } else {
                        System.out.println("Não foi possível remover (não existe ou tem pedido em andamento).");
                    }
                    break;
                case 0: break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void submenuPedidos() {
        int opcao;
        do {
            System.out.println("\n--- PEDIDOS ---");
            System.out.println("1 - Listar pedidos");
            System.out.println("2 - Novo pedido");
            System.out.println("3 - Adicionar item a pedido");
            System.out.println("4 - Avançar status");
            System.out.println("5 - Cancelar pedido");
            System.out.println("0 - Voltar");
            opcao = lerInt("Escolha: ");

            switch (opcao) {
                case 1: listarPedidos(); break;
                case 2: novoPedido(); break;
                case 3: adicionarItemAoPedido(); break;
                case 4: avancarPedido(); break;
                case 5: cancelarPedido(); break;
                case 0: break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void listarPedidos() {
        for (Pedido p : service.getPedidos()) {
            System.out.printf("Pedido %d | %s | %s | %s | Total: R$ %.2f%n",
                    p.getId(), p.getCliente().getNome(), p.getStatus(),
                    p.getEntrega().getDescricao(), p.calcularTotal());
        }
    }

    private void novoPedido() {
        int id = lerInt("ID do pedido: ");
        Cliente cliente = service.buscarClientePorId(lerInt("ID do cliente: "));
        if (cliente == null) {
            System.out.println("Cliente não encontrado.");
            return;
        }
        int tipo = lerInt("Entrega: 1 - Delivery | 2 - Retirada no balcão: ");
        ModalidadeEntrega entrega;
        if (tipo == 1) {
            entrega = new EntregaDelivery();
        } else {
            entrega = new RetiradaBalcao();
        }
        if (service.registrarPedido(new Pedido(id, cliente, entrega))) {
            System.out.println("Pedido criado!");
        } else {
            System.out.println("Já existe um pedido com esse ID.");
        }
    }

    private void adicionarItemAoPedido() {
        Pedido pedido = service.buscarPedidoPorId(lerInt("ID do pedido: "));
        if (pedido == null) {
            System.out.println("Pedido não encontrado.");
            return;
        }
        ItemCardapio item = service.buscarItemPorId(lerInt("ID do item: "));
        int qtd = lerInt("Quantidade: ");
        if (pedido.adicionarItem(item, qtd)) {
            System.out.println("Item adicionado!");
        } else {
            System.out.println("Não foi possível adicionar (pedido não está aberto, item inexistente/indisponível ou quantidade inválida).");
        }
    }

    private void avancarPedido() {
        Pedido pedido = service.buscarPedidoPorId(lerInt("ID do pedido: "));
        if (pedido == null) {
            System.out.println("Pedido não encontrado.");
        } else if (pedido.avancarStatus()) {
            System.out.println("Novo status: " + pedido.getStatus());
        } else {
            System.out.println("Não é possível avançar o status deste pedido.");
        }
    }

    private void cancelarPedido() {
        Pedido pedido = service.buscarPedidoPorId(lerInt("ID do pedido: "));
        if (pedido == null) {
            System.out.println("Pedido não encontrado.");
        } else if (pedido.cancelar()) {
            System.out.println("Pedido cancelado.");
        } else {
            System.out.println("Este pedido não pode mais ser cancelado.");
        }
    }

    private int lerInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um número inteiro válido.");
            }
        }
    }

    private double lerDouble(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Double.parseDouble(sc.nextLine().trim().replace(",", "."));
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido.");
            }
        }
    }

    private String lerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }
}
