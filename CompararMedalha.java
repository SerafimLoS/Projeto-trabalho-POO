import java.util.Comparator;

public class CompararMedalha implements Comparator<Ranking> {

    @Override
    public int compare(Ranking r1, Ranking r2) {
        
        if (r2.getTitles() != r1.getTitles())
            return Integer.compare(r2.getTitles(), r1.getTitles());

        
        if (r2.getSeconds() != r1.getSeconds())
            return Integer.compare(r2.getSeconds(), r1.getSeconds());

        
        return Integer.compare(r2.getThirds(), r1.getThirds());
    }
}
