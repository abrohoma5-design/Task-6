class GameCharacter {
    protected String name;
    protected int level;

    // Constructor
    public GameCharacter(String name, int level) {
        this.name = name;
        this.level = level;
    }

    // Method representing general action (to be overridden by subclasses)
    public void performAction() {
        System.out.println(name + " performs a generic action");
    }

    // Overloaded display methods
    public void displayDetails() {
        System.out.println("Character: " + name + " | Level: " + level);
    }

    public void displayDetails(String additionalInfo) {
        System.out.println("Character: " + name + " | Level: " + level + " | " + additionalInfo);
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public void setName(String name) {
        this.name = name;
    }
}