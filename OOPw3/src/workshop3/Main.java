package workshop3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Name n1 = new Name("John", "Smith");

        double[] scores = {80, 90, 85, 95};

        // Runtime Polymorphism
        XXXCompetitor c =
                new AdvancedCompetitor(1, n1, "Nepal", scores);

        System.out.println(c.getOverallScore());

        // Overloading
        System.out.println("Average: "
                + c.getOverallScore());

        System.out.println("Weighted: "
                + c.getOverallScore(1.5));

        // Upcasting
        CompetitorExample();

        // ArrayList Polymorphism
        ArrayList<XXXCompetitor> list =
                new ArrayList<>();

        list.add(new ArcheryCompetitor(
                2,
                new Name("Ram", "Sharma"),
                "Nepal",
                scores));

        list.add(new EsportsCompetitor(
                3,
                new Name("Hari", "Adhikari"),
                "India",
                scores,
                "Valorant"));

        list.add(new ShootingCompetitor(
                4,
                new Name("Sita", "Rai"),
                "Bhutan",
                scores));

        for (XXXCompetitor comp : list) {
            System.out.println(comp.getFullDetails());
        }

        // Downcasting
        if (c instanceof AdvancedCompetitor) {
            ((AdvancedCompetitor) c).extraTraining();
        }

        // Safe Downcasting
        XXXCompetitor e =
                new EsportsCompetitor(
                        5,
                        new Name("Alex", "Lee"),
                        "USA",
                        scores,
                        "PUBG");

        if (e instanceof EsportsCompetitor) {
            EsportsCompetitor eco =
                    (EsportsCompetitor) e;

            System.out.println(
                    eco.getGamePlayed());
        }

        // Invalid Downcasting
        try {
            XXXCompetitor a =
                    new ArcheryCompetitor(
                            6,
                            new Name("Tom", "Brown"),
                            "UK",
                            scores);

            EsportsCompetitor wrong =
                    (EsportsCompetitor) a;

        } catch (ClassCastException ex) {
            System.out.println(
                    "Invalid cast detected: "
                            + ex.getMessage());
        }

        // competitorID final
        /*
        c.setCompetitorID(100);
        Compilation Error:
        No setter because competitorID is final.
        */
    }

    public static void CompetitorExample() {

        XXXCompetitor comp =
                new ArcheryCompetitor(
                        7,
                        new Name("Chris", "Jones"),
                        "Canada",
                        new double[]{70, 80, 90});

        System.out.println(comp.getOverallScore());

        // comp.shootArrow();
        // Compilation Error
        // Parent reference cannot access child-only methods.
    }
}
