public class Warrior extends Character implements Fightable {

    private int strength;

    public Warrior(String name, int health, int strength) {
        super(name, health);
        this.strength = strength;
    }

    @Override
    public double power() {
        return strength * 2.0;
    }

    @Override
    public void fight() {
        System.out.println(getName() + " сражается мечом.");
    }
}

