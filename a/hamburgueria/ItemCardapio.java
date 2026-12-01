public abstract class ItemCardapio {
    private int id;
    private String nome;
    private double precoBase;
    private boolean disponivel;

    public ItemCardapio(int id, String nome, double precoBase) {
        this.id = id;
        this.nome = nome;
        this.precoBase = precoBase;
        this.disponivel = true;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return false;
        }
        this.nome = nome;
        return true;
    }

    public double getPrecoBase() {
        return precoBase;
    }

    public boolean setPrecoBase(double precoBase) {
        if (precoBase <= 0) {
            return false;
        }
        this.precoBase = precoBase;
        return true;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void alternarDisponibilidade() {
        this.disponivel = !this.disponivel;
    }

    public abstract double calcularPrecoFinal();
}
