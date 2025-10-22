public class B_Access_Modifiers { // Main class
    public static void main(String args[]){ // Main method, entry point of the program
        BankAccount Acc = new BankAccount(); // Create a new BankAccount object
        Acc.UserName = "Vineet Patil"; // Set the UserName field of the BankAccount object
        Acc.setPassword("sgvsd"); // Call the setPassword method to set the Password field
        System.out.println(Acc.UserName); // Print the UserName field to the console
    }    
}

class BankAccount { // BankAccount class
    public String UserName; // Public field UserName

    void setUserName(String newUserName) { // Method to set the UserName
        UserName = newUserName; // Assign the new user name to the UserName field
    }

    private String Password; // Private field Password
    public void setPassword(String pwd) { // Public method to set the Password
        Password = pwd; // Assign the new password to the Password field
    }
}



// Summary of Access Levels:
// Modifier	
// public	
// protected	
// no modifier (default)	
// private	
 