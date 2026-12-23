package workshop3;

public class ArcheryCompetitor extends XXXCompetitor {

    public ArcheryCompetitor(int id, Name name,
                             String country, double[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() + 10;
    }

    public void shootArrow() {
        System.out.println("Arrow Shot!");
    }
}