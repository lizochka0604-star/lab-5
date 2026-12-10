public interface Fightable {

    double power();

    void fight();

    default void showFight() {
        System.out.println("Персонаж готов к бою.");
    }
}


