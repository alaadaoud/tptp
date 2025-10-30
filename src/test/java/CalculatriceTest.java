import org.example.Calculatrice;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatriceTest {


    @Test
    void testAddition() {
        Calculatrice calc = new Calculatrice();
        assertEquals(5, calc.addition(2, 3));
    }

    @Test
    void testSoustraction() {
        Calculatrice calc = new Calculatrice();
        assertEquals(1, calc.soustraction(3, 2));
    }

    @Test
    void testMultiplication() {
        Calculatrice calc = new Calculatrice();
        assertEquals(6, calc.multiplication(2, 3));
    }

    @Test
    void testDivision() {
        Calculatrice calc = new Calculatrice();
        assertEquals(2, calc.division(6, 3));
    }

    @Test
    void testDivisionParZero() {
        Calculatrice calc = new Calculatrice();
        assertThrows(IllegalArgumentException.class, () -> calc.division(5, 0));
    }

    @Test
    void testDivisionParZeroooooo() {
        Calculatrice calc = new Calculatrice();
        assertThrows(IllegalArgumentException.class, () -> calc.division(5, 0));
    }
}
