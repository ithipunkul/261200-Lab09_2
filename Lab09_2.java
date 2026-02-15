package oop.lsp;

import java.util.ArrayList;
import java.util.List;

public class Lab09_2 {
    public static void main(String[] args) {
        // 1. Creating different bird types
        Sparrow sparrow = new Sparrow();
        Eagle eagle = new Eagle();
        Penguin penguin = new Penguin();
        Ostrich ostrich = new Ostrich();

        System.out.println("=== 1. Individual Behaviors ===");
        sparrow.fly();
        penguin.move(); // Penguin only moves, cannot fly

        System.out.println("\n=== 2. Polymorphic Collection (All Moveables) ===");
        List<Moveable> allBirds = new ArrayList<>();
        allBirds.add(sparrow);
        allBirds.add(eagle);
        allBirds.add(penguin);
        allBirds.add(ostrich);
        for (Moveable bird : allBirds) {
            // Polymorphism in action: Java calls the specific move() for each bird
            bird.move();
        }
        System.out.println("\n=== 2b. Polymorphic Collection (Only Flyers) ===");
        List<Flyable> flyingBirds = new ArrayList<>();
        flyingBirds.add(sparrow);
        flyingBirds.add(eagle);
        //flyingBirds.add(penguin); // COMPILER ERROR: This prevents logical issues before they happen!

        for (Flyable bird : flyingBirds) {
            bird.fly();
        }
        // --- Requirement 3: How any Flyable can be used where a Moveable is expected ---
        System.out.println("\n=== 3. Flyable used as Moveable ===");
        // We pass an Eagle (Flyable) to a method expecting a Moveable.
        // This works because Flyable extends Moveable.
        doMoveCheck(eagle);

        // --- Requirement 4: Avoiding runtime errors/logical issues ---
        System.out.println("\n=== 4. Safety Check (LSP Compliance) ===");

        // Let's simulate a BAD design where we force a Penguin to be Flyable
        class BadPenguin implements Flyable {
            @Override
            public void move() { System.out.println("BadPenguin: Sliding."); }

            @Override
            public void fly() {
                // THIS IS THE LSP VIOLATION!
                throw new UnsupportedOperationException("Error: Penguins cannot fly!");
            }
        }
        Flyable badPenguin = new BadPenguin();

        try {
            System.out.println("Attempting to make a badly designed penguin fly...");
            badPenguin.fly();
        } catch (UnsupportedOperationException e) {
            System.out.println("CRASH CAUGHT: " + e.getMessage());
            System.out.println("Conclusion: Our segregated interfaces (Moveable/Flyable) avoid this runtime crash!");
        }
    }
    // Helper method for Requirement 3
    public static void doMoveCheck(Moveable m) {
        System.out.print("Checking movement: ");
        m.move();
    }
}


