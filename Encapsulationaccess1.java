package workshopoop3;

 class Name {
 private String firstName;
 private String lastName;

 public Name(String firstName, String lastName) {
     this.firstName = firstName;
     this.lastName = lastName;
 }

 // Getters and setters
 public String getFirstName() {
     return firstName;
 }

 public void setFirstName(String firstName) {
     this.firstName = firstName;
 }

 public String getLastName() {
     return lastName;
 }

 public void setLastName(String lastName) {
     this.lastName = lastName;
 }

 public String getFullName() {
     return firstName + " " + lastName;
 }
}


 class XXXCompetitor {
  private int competitorID;
  private Name name;
  private String level;
  private String country;

  public XXXCompetitor(int competitorID, Name name, String level, String country) {
      setCompetitorID(competitorID);
      this.name = name;
      setLevel(level);
      this.country = country;
  }

  // Getters
  public int getCompetitorID() {
      return competitorID;
  }

  public Name getName() {
      return name;
  }

  public String getLevel() {
      return level;
  }

  public String getCountry() {
      return country;
  }

  // Setters with validation
  public void setCompetitorID(int competitorID) {
      if (competitorID < 0) {
          throw new IllegalArgumentException("Competitor ID cannot be negative.");
      }
      this.competitorID = competitorID;
  }

  public void setName(Name name) {
      this.name = name;
  }

  public void setLevel(String level) {
      if (!level.equals("Beginner") && !level.equals("Intermediate") && !level.equals("Advanced")) {
          throw new IllegalArgumentException("Level must be Beginner, Intermediate, or Advanced.");
      }
      this.level = level;
  }

  public void setCountry(String country) {
      this.country = country;
  }


  public double getOverallScore() {
    
      return Math.random() * 100;
  }

 
  public void displayInfo() {
      System.out.println("ID: " + competitorID);
      System.out.println("Name: " + name.getFullName());
      System.out.println("Level: " + level);
      System.out.println("Country: " + country);
      System.out.println("Score: " + getOverallScore());
  }
}


public class Encapsulationaccess1 {
	public static void main(String[] args ) {
		  Name name1 = new Name("Pramod", "Kunwar");
	        XXXCompetitor comp1 = new XXXCompetitor(101, name1, "Advanced", "Nepal");

	        comp1.displayInfo();

	      
	        comp1.setLevel("Intermediate");
	        comp1.setCountry("USA");

	        System.out.println("\nAfter updates:");
	        comp1.displayInfo();
	}

}
