public class Mage extends Character implements Fightable {

    private int magic;

    public Mage(String name, int health, int magic) {
        super(name, health);
        this.magic = magic;
    }

    @Override
    public double power() {
        return magic * 3.0;
    }

    @Override
    public void fight() {
        System.out.println(getName() + " использует магию.");
    }
}

