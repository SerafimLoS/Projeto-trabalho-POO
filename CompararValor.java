import java.util.Comparator;

public class CompararValor implements Comparator<Ranking> {

    private final int valorTitulo;
    private final int valorSegundo;
    private final int valorTerceiro;

    public CompararValor(int v1, int v2, int v3) {
        this.valorTitulo = v1;
        this.valorSegundo = v2;
        this.valorTerceiro = v3;
    }

    @Override
    public int compare(Ranking r1, Ranking r2) {

        int pontos1 = r1.getTitles()  * valorTitulo +
                      r1.getSeconds() * valorSegundo +
                      r1.getThirds()  * valorTerceiro;

        int pontos2 = r2.getTitles()  * valorTitulo +
                      r2.getSeconds() * valorSegundo +
                      r2.getThirds()  * valorTerceiro;

        return Integer.compare(pontos2, pontos1);
    }
}
