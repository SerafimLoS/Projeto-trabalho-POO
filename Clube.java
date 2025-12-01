public class Clube implements Ranking {

    private final String name;
    private int titles = 0;
    private int seconds = 0;
    private int thirds = 0;
    private int goals = 0;

    public Clube(String name) {
        this.name = name;
    }

    @Override public String getName() { return name; }
    @Override public int getTitles() { return titles; }
    @Override public int getSeconds() { return seconds; }
    @Override public int getThirds() { return thirds; }
    @Override public int getGoals() { return goals; }

    @Override public void addGoals(int g) { goals += g; }
    @Override public void incrementTitle() { titles++; }
    @Override public void incrementSecond() { seconds++; }
    @Override public void incrementThird() { thirds++; }

    @Override
    public String toString() {
        return String.format("%s | gols=%d | 1º=%d | 2º=%d | 3º=%d",
                name, goals, titles, seconds, thirds);
    }
}
