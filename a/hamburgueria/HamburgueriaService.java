import java.util.ArrayList;

public class HamburgueriaService {
    private ArrayList<ItemCardapio> cardapio = new ArrayList<>();
    private ArrayList<Cliente> clientes = new ArrayList<>();
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public ArrayList<ItemCardapio> getCardapio() {
        return cardapio;
    }

    public ArrayList<Cliente> getClientes() {
        return clientes;
    }

    public ArrayList<Pedido> getPedidos() {
        return pedidos;
    }

    public boolean cadastrarItem(ItemCardapio item){
        if (item == null) {
            return false;
        }
        if (buscarItemPorId(item.getId()) != null) {
            return false;
        }
        cardapio.add(item);
        return true;
    }

    public ItemCardapio buscarItemPorId(int id) {
        for (ItemCardapio item : cardapio) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean removerItem(int id){
        ItemCardapio item = buscarItemPorId(id);
        if (item == null) {
            return false;
        }
        for (Pedido pedido : pedidos) {
            for (ItemPedido ip : pedido.getItens()) {
                if (ip.getItem() == item) {
                    return false;
                }
            }
        }
        cardapio.remove(item);
        return true;
    }

    public boolean cadastrarCliente(Cliente cliente) {
        if (cliente == null) {
            return false;
        }
        if (buscarClientePorId(cliente.getId()) != null) {
            return false;
        }
        clientes.add(cliente);
        return true;
    }

    public Cliente buscarClientePorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    public boolean removerCliente(int id) {
        Cliente cliente = buscarClientePorId(id);
        if (cliente == null) {
            return false;
        }
        for (Pedido pedido : pedidos) {
            if (pedido.getCliente() == cliente
                    && (pedido.getStatus() == StatusPedido.ABERTO
                    || pedido.getStatus() == StatusPedido.EM_PREPARO)) {
                return false;
            }
        }
        clientes.remove(cliente);
        return true;
    }

    public boolean registrarPedido(Pedido pedido) {
        if (pedido == null) {
            return false;
        }
        for (Pedido p : pedidos) {
            if (p.getId() == pedido.getId()) {
                return false;
            }
        }
        pedidos.add(pedido);
        return true;
    }

    public Pedido buscarPedidoPorId(int id) {
        for (Pedido pedido : pedidos) {
            if (pedido.getId() == id) {
                return pedido;
            }
        }
        return null;
    }

    public String gerarRelatorioFaturamento() {
        int concluidos = 0;
        double total = 0.0;
        for (Pedido pedido : pedidos) {
            if (pedido.getStatus() == StatusPedido.CONCLUIDO) {
                concluidos++;
                total += pedido.calcularTotal();
            }
        }
        return "=== Relatório de Faturamento ===\n"
                + "Pedidos concluídos: " + concluidos + "\n"
                + String.format("Total faturado: R$ %.2f", total);
    }

    public String gerarRelatorioPedidosPorStatus() {
        StatusPedido[] todos = StatusPedido.values();
        int[] contagem = new int[todos.length];
        for (Pedido pedido : pedidos) {
            contagem[pedido.getStatus().ordinal()]++;
        }
        String relatorio = "=== Pedidos por Status ===\n";
        for (int i = 0; i < todos.length; i++) {
            relatorio += todos[i] + ": " + contagem[i] + "\n";
        }
        return relatorio;
    }
}
