public class Bebida extends ItemCardapio{
    private int volumeMl;
    private boolean gelada;

    public Bebida(int id, String nome, double precoBase, int volumeMl, boolean gelada) {
        super(id, nome, precoBase);
        this.volumeMl = volumeMl;
        this.gelada = gelada;
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public boolean setVolumeMl(int volumeMl) {
        if (volumeMl <= 0) {
            return false;
        }
        this.volumeMl = volumeMl;
        return true;
    }

    public boolean isGelada() {
        return gelada;
    }

    public void setGelada(boolean gelada) {
        this.gelada = gelada;
    }

    @Override
    public double calcularPrecoFinal() {
        if (volumeMl > 350) {
            return getPrecoBase() + 3.0;
        }
        return getPrecoBase();
    }
}
