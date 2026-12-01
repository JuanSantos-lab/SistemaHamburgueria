public class Hamburguer extends ItemCardapio{
    private String pontoCarne;
    private int qtdAdicionais;

    public Hamburguer(int id, String nome, double precoBase, String pontoCarne, int qtdAdicionais) {
        super(id, nome, precoBase);
        this.pontoCarne = pontoCarne;
        this.qtdAdicionais = qtdAdicionais;
    }

    public String getPontoCarne() {
        return pontoCarne;
    }

    public boolean setPontoCarne(String pontoCarne) {
        if (pontoCarne == null || pontoCarne.trim().isEmpty()) {
            return false;
        }
        this.pontoCarne = pontoCarne;
        return true;
    }

    public int getQtdAdicionais() {
        return qtdAdicionais;
    }

    public boolean setQtdAdicionais(int qtdAdicionais) {
        if (qtdAdicionais < 0) {
            return false;
        }
        this.qtdAdicionais = qtdAdicionais;
        return true;
    }

    @Override
    public double calcularPrecoFinal() {
        return getPrecoBase() + (qtdAdicionais * 4.0);
    }
}
