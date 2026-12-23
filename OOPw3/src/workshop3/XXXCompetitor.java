package workshop3;

public class XXXCompetitor {
    private final int competitorID;
    private Name name;
    private String level;
    private String country;
    protected double[] scores;

    public XXXCompetitor(int competitorID, Name name,
                         String level, String country,
                         double[] scores) {

        if (competitorID < 0) {
            throw new IllegalArgumentException("ID cannot be negative");
        }

        this.competitorID = competitorID;
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores;
    }

    public int getCompetitorID() {
        return competitorID;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        if (level.equals("Beginner") ||
            level.equals("Intermediate") ||
            level.equals("Advanced")) {
            this.level = level;
        } else {
            throw new IllegalArgumentException("Invalid Level");
        }
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double[] getScores() {
        return scores;
    }

    public void setScores(double[] scores) {
        this.scores = scores;
    }

    public double getOverallScore() {
        double sum = 0;

        for (double score : scores) {
            sum += score;
        }

        return sum / scores.length;
    }

    // Overloaded version
    public double getOverallScore(double weight) {
        return getOverallScore() * weight;
    }

    public String getFullDetails() {
        return "ID: " + competitorID +
                ", Name: " + name +
                ", Level: " + level +
                ", Country: " + country +
                ", Score: " + getOverallScore();
    }
}