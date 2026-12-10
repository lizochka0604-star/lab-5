public class Service {

    private Character[] characters;
    private Fightable[] fighters;
    private Healable[] healers;

    public double totalPower(Fightable[] fighters) {

        double sum = 0;

        for (int i = 0; i < fighters.length; i++) {
            sum += fighters[i].power();
        }

        return sum;
    }
    public Service(Character[] characters,
                   Fightable[] fighters,
                   Healable[] healers) {

        this.characters = characters;
        this.fighters = fighters;
        this.healers = healers;
    }

    // Расчёт суммы через переданный функциональный интерфейс
    public double calculateSum(Character[] characters,
                               Calculation calculation) {

        double sum = 0;

        for (int i = 0; i < characters.length; i++) {
            sum += calculation.calculate(characters[i]);
        }

        return sum;
    }

    // Отбор персонажей по условию
    public void printSelected(Selection selection) {

        for (int i = 0; i < characters.length; i++) {

            if (selection.test(characters[i])) {
                System.out.println(
                        characters[i].getName() +
                                " | Сила: " + characters[i].power()
                );
            }
        }
    }

    // Отчёт по всем подготовленным объектам
    public void printReport() {

        System.out.println("\n===== ОТЧЁТ =====");

        System.out.println("\nВсе персонажи:");

        for (int i = 0; i < characters.length; i++) {
            System.out.println(
                    characters[i].getName() +
                            " | Здоровье: " + characters[i].getHealth() +
                            " | Сила: " + characters[i].power()
            );
        }

        System.out.println("\nПерсонажи, участвующие в бою:");

        for (int i = 0; i < fighters.length; i++) {
            fighters[i].showFight();
            fighters[i].fight();
        }

        System.out.println("\nПерсонажи, использующие лечение:");

        for (int i = 0; i < healers.length; i++) {
            healers[i].heal();
        }
    }
}

