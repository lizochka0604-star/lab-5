public class Main {

    public static void main(String[] args) {

        // Создание объектов
        Warrior warrior = new Warrior("Воин", 100, 50);
        Mage mage = new Mage("Маг", 80, 40);
        Healer healer = new Healer("Целитель", 90, 30);

        // Массив базового класса
        Character[] characters = {
                warrior, mage, healer
        };

        // Массив интерфейса Fightable
        Fightable[] fighters = {
                warrior, mage
        };

        // Массив интерфейса Healable
        Healable[] healers = {
                healer
        };

        // Создание сервиса
        Service service = new Service(
                characters, fighters, healers
        );

        // =================================
        // 1. Анонимный класс Calculation
        // =================================

        Calculation anonymousCalculation = new Calculation() {

            @Override
            public double calculate(Character character) {
                return character.power();
            }
        };

        double sum1 = service.calculateSum(
                characters, anonymousCalculation
        );

        System.out.println("Сумма через анонимный класс: " + sum1);

        // =================================
        // 2. Лямбда Calculation
        // =================================

        Calculation lambdaCalculation =
                character -> character.power();

        double sum2 = service.calculateSum(
                characters, lambdaCalculation
        );

        System.out.println("Сумма через лямбду: " + sum2);

        System.out.println("Совпадение сумм: " + (sum1 == sum2));

        // =================================
        // 3. Selection: первый порог
        // =================================

        double threshold1 = 100;

        Selection selection1 =
                character -> character.power() > threshold1;

        System.out.println("\nПерсонажи с силой больше "
                + threshold1 + ":");

        service.printSelected(selection1);

        // =================================
        // 4. Selection: второй порог
        // =================================

        double threshold2 = 70;

        Selection selection2 =
                character -> character.power() > threshold2;

        System.out.println("\nПерсонажи с силой больше "
                + threshold2 + ":");

        service.printSelected(selection2);

        // =================================
        // 5. Ссылка на метод через Runnable
        // =================================

        Runnable report = service::printReport;

        report.run();
    }
}

