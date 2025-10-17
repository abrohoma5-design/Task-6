class Mage extends GameCharacter {
    private int mana;
    private String name;

    public Mage(String name, int level, int mana) {
        super(name, level);
        this.mana = mana;
    }

    @Override
    public void performAction() {
        System.out.println(name + " casts a powerful spell using " + mana + " mana!");
    }

    public void displayDetails() {
        System.out.println("Mage: " + name + " | Level: " + level + " | Mana: " + mana);
    }
}