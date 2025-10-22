// Define the main class for the program
public class U_interface {
    // The main method, entry point of the program
    public static void main(String[] args) {
        // Create an instance of Queen
        Queen q = new Queen();
        // Call the moves method for Queen
        q.moves();

        King k=new King();
        k.moves();
        Rook R=new Rook();
        R.moves();
        
        // Create an instance of Bear
        Bear B = new Bear();
        // Call the eat method for Bear
        B.eat(); 
    }
}

// Define the Herbivore interface with an eat method
interface Herbivore {
    void eat();
}

// Define the Carnivore interface with an eat method
interface Carnivore {
    void eat();
}

// Define a class Bear that implements both Herbivore and Carnivore interfaces
class Bear implements Herbivore, Carnivore {
    // Implementation of the eat method
    public void eat() {
        System.out.println("eat Herbivore and Carnivore food");
    }
}

// Define the ChessPlayer interface with a moves method
interface ChessPlayer {
    void moves();
}

// Define a class Queen that implements the ChessPlayer interface
class Queen implements ChessPlayer {
    // Implementation of the moves method
    public void moves() {
        System.out.println("up, down, right, left, diagonal (in all 4 directions)");
    }
}

// Define a class Rook that implements the ChessPlayer interface
class Rook implements ChessPlayer {
    // Implementation of the moves method
    public void moves() {
        System.out.println("up, down, right, left");
    }
}

// Define a class King that implements the ChessPlayer interface
class King implements ChessPlayer {
    // Implementation of the moves method
    public void moves() {
        System.out.println("up, down, right, left, diagonal (by 1 step)");
    }
}
