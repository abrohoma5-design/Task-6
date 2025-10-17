public class GameSystem {

    // Method demonstrating runtime polymorphism
    public static void demonstrateAction(GameCharacter character) {
        System.out.print("Runtime Polymorphism: ");
        character.performAction();
    }

    public GameSystem() {
    }

    public static void main(String[] args) {
        System.out.println("=== GAME CHARACTER SYSTEM DEMONSTRATION ===\n");

        // Create objects of the two subclasses
        Warrior warrior = new Warrior("Conan", 15, 85);
        Mage mage = new Mage("Gandalf", 20, 150);

        System.out.println("1. DIRECT METHOD CALLS (Method Overriding):");
        System.out.println("--------------------------------------------");

        // Call action method on each object to demonstrate method overriding
        warrior.performAction();
        mage.performAction();

        System.out.println("\n2. OVERLOADED METHOD DEMONSTRATION:");
        System.out.println("-----------------------------------");

        // Call overloaded methods for displaying details
        System.out.println("Warrior details:");
        warrior.displayDetails(); // No parameters
        warrior.displayDetails("Specialty: Melee Combat"); // With parameter

        System.out.println("\nMage details:");
        mage.displayDetails(); // No parameters
        mage.displayDetails("Specialty: Elemental Magic"); // With parameter

        System.out.println("\n3. RUNTIME POLYMORPHISM DEMONSTRATION:");
        System.out.println("--------------------------------------");

        // Use runtime polymorphism with base class reference
        GameCharacter character1 = new Warrior("Aragorn", 18, 75);
        GameCharacter character2 = new Mage("Merlin", 25, 200);

        // Demonstrate dynamic behavior
        demonstrateAction(warrior);
        demonstrateAction(mage);
        demonstrateAction(character1);
        demonstrateAction(character2);

        System.out.println("\n4. ARRAY OF BASE CLASS TYPE:");
        System.out.println("---------------------------");

        // Create an array of base class type containing different subclasses
        GameCharacter[] party = {
                new Warrior("Thor", 30, 95),
                new Mage("Dr. Strange", 28, 180),
                new Warrior("Xena", 22, 80),
                new Mage("Morgana", 26, 160)
        };

        // Process all characters using runtime polymorphism
        for (GameCharacter character : party) {
            demonstrateAction(character);
            character.displayDetails(); // This will call the appropriate overridden method
            System.out.println(); // Empty line for readability
        }

        System.out.println("=== DEMONSTRATION COMPLETE ===");
    }
}