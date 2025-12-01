import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class SortUtils {

    public static <T extends Ranking> void ordenar(List<T> lista, Comparator<Ranking> comp) {
        Collections.sort(lista, comp);
    }

    public static <T extends Ranking> void sortAndPrint(List<T> lista, Comparator<Ranking> comp, int limit) {
        Collections.sort(lista, comp);

        for (int i = 0; i < Math.min(limit, lista.size()); i++) {
            System.out.println(lista.get(i));
        }
    }
}
