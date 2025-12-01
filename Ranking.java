public interface Ranking {
    String getName();
    int getTitles();
    int getSeconds();
    int getThirds();
    int getGoals();

    void addGoals(int g);
    void incrementTitle();
    void incrementSecond();
    void incrementThird();
}
