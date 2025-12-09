package workshopoop3;
//Name.java
 final class Name1 {
 private final String firstName;
 private final String lastName;

 // Constructor
 public Name1(String firstName, String lastName) {
     if (firstName == null || lastName == null) {
         throw new IllegalArgumentException("Names cannot be null.");
     }
     this.firstName = firstName;
     this.lastName = lastName;
 }

 // Getters
 public String getFirstName() {
     return firstName;
 }

 public String getLastName() {
     return lastName;
 }


 public String getFullName() {
     return firstName + " " + lastName;
 }
}


public class ImmutableObjects2 {
		public static void main(String[] args) {
			 Name1 name = new Name1("Pramod", "Kunwar");

		        System.out.println("Full Name: " + name.getFullName());

		        // Try to change the name (not allowed)
//		         name.firstName = "Ram"; //  Compilation error
		        // name.setFirstName("Ram"); //  No setter available

		        // Confirm immutability
		        System.out.println("After attempted change:");
		        System.out.println("Full Name: " + name.getFullName());
			
		}
		
}
