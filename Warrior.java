class Warrior extends GameCharacter {
    private int strength;

    public Warrior(String name, int level, int strength) {
        super(name, level);
        this.strength = strength;
    }

    @Override
    public void performAction() {
        System.out.println(name + " swings a massive sword with " + strength + " strength!");
    }

    public void displayDetails() {
        System.out.println("Warrior: " + name + " | Level: " + level + " | Strength: " + strength);
        System.out.println("ibrahim osman Assignmrnt");
    }

}