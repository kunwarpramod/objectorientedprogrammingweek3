package workshopoop3;

// Outer class to demonstrate final keyword
class FinalKeywordDemo {

    // Immutable Name class
    static final class Name {
        private final String firstName;
        private final String lastName;

        public Name(String firstName, String lastName) {
            this.firstName = firstName;
            this.lastName = lastName;
        }

        public String getFullName() {
            return firstName + " " + lastName;
        }
    }

    // XXXCompetitor with final competitorID
    static class XXXCompetitor {
        private final int competitorID; // final field
        private Name name;
        private String level;
        private String country;

        public XXXCompetitor(int competitorID, Name name, String level, String country) {
            if (competitorID < 0) throw new IllegalArgumentException("ID cannot be negative.");
            this.competitorID = competitorID;
            this.name = name;
            this.level = level;
            this.country = country;
        }

        public int getCompetitorID() {
            return competitorID;
        }

        public void displayInfo() {
            System.out.println("ID: " + competitorID);
            System.out.println("Name: " + name.getFullName());
            System.out.println("Level: " + level);
            System.out.println("Country: " + country);
        }
    }

    // CompetitionRules with final method
    static class CompetitionRules {
        public final void displayRules() {
            System.out.println("Rules: No cheating, be respectful, and follow time limits.");
        }
    }

    // Attempt to override final method (will cause compilation error if uncommented)
    /*
    static class CustomRules extends CompetitionRules {
        @Override
        public void displayRules() {
            System.out.println("Custom Rules: You can override.");
        }
    }
    */
}

public class StaticandFinal {
    public static void main(String[] args) {
        // Use fully qualified class names
        FinalKeywordDemo.Name name = new FinalKeywordDemo.Name("Pramod", "Kunwar");
        FinalKeywordDemo.XXXCompetitor comp = new FinalKeywordDemo.XXXCompetitor(101, name, "Advanced", "Nepal");

        comp.displayInfo();

        // Attempt to change final field (uncomment to see compilation error)
        // comp.competitorID = 202;

        FinalKeywordDemo.CompetitionRules rules = new FinalKeywordDemo.CompetitionRules();
        rules.displayRules();
    }
}