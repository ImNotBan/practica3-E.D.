package C_CUES;

public class Cliente {
    private int tSortida;
    private int tArrivada;

    public Cliente(int tArrivada) {
        this.tArrivada = tArrivada;
    }

    //getters i setters
    public int getSortida() {
        return tSortida;
    }

    public void setSortida(int tSortida) {
        this.tSortida = tSortida;
    }

    public int getArrivada() {
        return tArrivada;
    }

    public int Total() {
        return tSortida - tArrivada;
    }
}
