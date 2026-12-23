package workshop3;

public class EsportsCompetitor extends XXXCompetitor {

    private String gamePlayed;

    public EsportsCompetitor(int id, Name name,
                             String country, double[] scores,
                             String gamePlayed) {
        super(id, name, "Intermediate", country, scores);
        this.gamePlayed = gamePlayed;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }
}