public class Healer extends Character implements Healable {

    private int healingPower;

    public Healer(String name, int health, int healingPower) {
        super(name, health);
        this.healingPower = healingPower;
    }

    @Override
    public double power() {
        return healingPower * 1.5;
    }

    @Override
    public void heal() {
        System.out.println(getName() + " лечит союзников.");
    }
}

