package workshopoop3;

import java.util.ArrayList;

class Competitor {
    protected String name;
    protected String country;

    public Competitor(String name, String country) {
        this.name = name;
        this.country = country;
    }

    public double getOverallScore() {
        return 0.0;
    }

    public String getFullDetails() {
        return "Name: " + name + ", Country: " + country + ", Score: " + getOverallScore();
    }
}

class ArcheryCompetitor extends Competitor {
    private int arrowHits;

    public ArcheryCompetitor(String name, String country, int arrowHits) {
        super(name, country);
        this.arrowHits = arrowHits;
    }

    @Override
    public double getOverallScore() {
        return arrowHits * 1.5;
    }

    public void showBowType() {
        System.out.println(name + " uses a recurve bow.");
    }
}

class EsportsCompetitor extends Competitor {
    private String gamePlayed;

    public EsportsCompetitor(String name, String country, String gamePlayed) {
        super(name, country);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public double getOverallScore() {
        return 88.5;
    }

    public String getGamePlayed() {
        return gamePlayed;
    }
}

class ShootingCompetitor extends Competitor {
    private int targetHits;

    public ShootingCompetitor(String name, String country, int targetHits) {
        super(name, country);
        this.targetHits = targetHits;
    }

    @Override
    public double getOverallScore() {
        return targetHits * 2.0;
    }

    public void showGunType() {
        System.out.println(name + " uses a 10m air rifle.");
    }
}

class AdvancedCompetitors extends Competitor {
    private int bonusPoints;

    public AdvancedCompetitors(String name, String country, int bonusPoints) {
        super(name, country);
        this.bonusPoints = bonusPoints;
    }

    @Override
    public double getOverallScore() {
        return 100 + bonusPoints;
    }

    public void extraTraining() {
        System.out.println(name + " has completed extra training sessions.");
    }
}

public class Casting {
    public static void main(String[] args) {
        // Task 8: Upcasting
        Competitor c = new AdvancedCompetitors("Pramod", "Nepal", 20);
        System.out.println("Score via upcast reference: " + c.getOverallScore());

        // Task 9: ArcheryCompetitor upcast
        Competitor arch = new ArcheryCompetitor("Aarav", "India", 30);
        System.out.println("Archery Score: " + arch.getOverallScore());

        // Task 10: ArrayList of upcasted competitors
        ArrayList<Competitor> competitors = new ArrayList<>();
        competitors.add(new ArcheryCompetitor("Aarav", "India", 30));
        competitors.add(new EsportsCompetitor("Luna", "USA", "Valorant"));
        competitors.add(new ShootingCompetitor("Maya", "UK", 40));
        competitors.add(new AdvancedCompetitors("Pramod", "Nepal", 20));

        for (Competitor comp : competitors) {
            System.out.println(comp.getFullDetails());
        }

        // Task 11: Downcasting
        AdvancedCompetitors ac = (AdvancedCompetitors) c;
        ac.extraTraining();

        // Task 12: instanceof checks
        for (Competitor comp : competitors) {
            if (comp instanceof EsportsCompetitor) {
                EsportsCompetitor e = (EsportsCompetitor) comp;
                System.out.println("Game Played: " + e.getGamePlayed());
            } else if (comp instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) comp).showBowType();
            } else if (comp instanceof ShootingCompetitor) {
                ((ShootingCompetitor) comp).showGunType();
            } else if (comp instanceof AdvancedCompetitors) {
                ((AdvancedCompetitors) comp).extraTraining();
            }
        }

        // Task 13: Safe downcast
        Competitor eComp = new EsportsCompetitor("Luna", "USA", "Valorant");
        if (eComp instanceof EsportsCompetitor) {
            EsportsCompetitor e = (EsportsCompetitor) eComp;
            System.out.println("Safely downcasted: " + e.getGamePlayed());
        }

        // Task 14: Unsafe downcast with exception handling
        Competitor archComp = new ArcheryCompetitor("Aarav", "India", 30);
        try {
            EsportsCompetitor wrongCast = (EsportsCompetitor) archComp;
            System.out.println(wrongCast.getGamePlayed());
        } catch (ClassCastException ex) {
            System.out.println("Caught ClassCastException: Cannot cast ArcheryCompetitor to EsportsCompetitor.");
        }
    }
}