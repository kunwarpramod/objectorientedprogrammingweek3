package workshopoop3;

// Base Competitor class
class XXXXCompetitor {
    private int competitorID;
    private Name4 name; 
    private String level;
    private String country;

    // Constructor now uses Name4
    public XXXXCompetitor(int competitorID, Name4 name, String level, String country) {
        this.competitorID = competitorID;
        this.name = name;
        this.level = level;
        this.country = country;
    }

    public double getOverallScore() {
        return 0.0; 
    }

    // Overloaded: average of scores
    public double getOverallScore(double[] scores) {
        double sum = 0;
        for (double s : scores) sum += s;
        return scores.length > 0 ? sum / scores.length : 0;
    }

    // Overloaded: weighted average
    public double getOverallScore(double[] scores, double[] weights) {
        if (scores.length != weights.length) 
            throw new IllegalArgumentException("Mismatched lengths");
        double weightedSum = 0, totalWeight = 0;
        for (int i = 0; i < scores.length; i++) {
            weightedSum += scores[i] * weights[i];
            totalWeight += weights[i];
        }
        return totalWeight > 0 ? weightedSum / totalWeight : 0;
    }
}

// Name class - renamed consistently
final class Name4 {
    private final String firstName;
    private final String lastName;

    public Name4(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }
}

// Subclasses - updated to use Name4
class BeginnerCompetitor extends XXXXCompetitor {
    public BeginnerCompetitor(int id, Name4 name, String country) {  // Changed to Name4
        super(id, name, "Beginner", country);
    }

    @Override
    public double getOverallScore() {
        return 50.0;
    }
}

class IntermediateCompetitor extends XXXXCompetitor {
    public IntermediateCompetitor(int id, Name4 name, String country) {  // Changed to Name4
        super(id, name, "Intermediate", country);
    }

    @Override
    public double getOverallScore() {
        return 75.0;
    }
}

class AdvancedCompetitor extends XXXXCompetitor {
    public AdvancedCompetitor(int id, Name4 name, String country) {  // Changed to Name4
        super(id, name, "Advanced", country);
    }

    @Override
    public double getOverallScore() {
        return 90.0;
    }
}

// Main class
public class Polymorphism3 {
    public static void main(String[] args) {
     
        XXXXCompetitor c = new AdvancedCompetitor(101, new Name4("Pramod", "Kunwar"), "Nepal");
        System.out.println("Runtime Polymorphism Score: " + c.getOverallScore());

        double[] scores = {80, 85, 90};
        double[] weights = {0.2, 0.3, 0.5};

        System.out.println("Average Score: " + c.getOverallScore(scores));
        System.out.println("Weighted Score: " + c.getOverallScore(scores, weights));
        
 
        System.out.println("\n=== Testing All Competitor Types ===");
        
        XXXXCompetitor[] competitors = {
            new BeginnerCompetitor(102, new Name4("Alice", "Smith"), "USA"),
            new IntermediateCompetitor(103, new Name4("Bob", "Johnson"), "UK"),
            new AdvancedCompetitor(104, new Name4("Charlie", "Brown"), "Australia")
        };
        
        for (XXXXCompetitor comp : competitors) {
            System.out.println("Competitor Score: " + comp.getOverallScore());
        }
    }
}