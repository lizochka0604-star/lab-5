import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CharacterServiceTest {

    private final Warrior warrior =
            new Warrior("Воин", 100, 50);

    private final Mage mage =
            new Mage("Маг", 80, 40);

    private final Healer healer =
            new Healer("Целитель", 90, 30);

    private final Character[] characters = {
            warrior, mage, healer
    };

    private final Fightable[] fighters = {
            warrior, mage
    };

    private final Healable[] healers = {
            healer
    };

    private final Service service =
            new Service(characters, fighters, healers);

    @Test
    void powerFormulas() {
        assertEquals(100, warrior.power(), 1e-9);
        assertEquals(120, mage.power(), 1e-9);
        assertEquals(45, healer.power(), 1e-9);
    }

    @Test
    void totalPower() {
        assertEquals(220, service.totalPower(fighters), 1e-9);
    }

    @Test
    void anonymousAndLambdaAgree() {

        Calculation anonymous =
                new Calculation() {
                    @Override
                    public double calculate(Character character) {
                        return character.power();
                    }
                };

        Calculation lambda =
                character -> character.power();

        double first =
                service.calculateSum(characters, anonymous);

        double second =
                service.calculateSum(characters, lambda);

        assertEquals(265, first, 1e-9);
        assertEquals(first, second, 1e-9);
    }

    @Test
    void selectionWithCapturedThresholds() {

        double threshold1 = 70;
        double threshold2 = 100;

        Selection first =
                character -> character.power() > threshold1;

        Selection second =
                character -> character.power() > threshold2;

        assertTrue(first.test(warrior));
        assertTrue(first.test(mage));
        assertFalse(first.test(healer));

        assertFalse(second.test(warrior));
        assertTrue(second.test(mage));
        assertFalse(second.test(healer));
    }

    @Test
    void emptyArraysReturnZero() {

        assertEquals(
                0,
                service.totalPower(new Fightable[0]),
                1e-9
        );

        assertEquals(
                0,
                service.calculateSum(
                        new Character[0],
                        Character::power
                ),
                1e-9
        );
    }
}
