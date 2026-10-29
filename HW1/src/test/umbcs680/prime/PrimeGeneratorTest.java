package umbcs680.prime;

import java.util.LinkedList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PrimeGeneratorTest {
    @Test
    public void primesFrom24To28() {
        PrimeGenerator pGen = new PrimeGenerator(24, 28);
        LinkedList<Long> expected = new LinkedList<>();
        pGen.generatePrimes();
        assertIterableEquals(expected, pGen.getPrimes());
    }
    @Test
    public void primesFrom10To30() {
        PrimeGenerator pGen = new PrimeGenerator(10, 30);
        LinkedList<Long> expected = new LinkedList<>(Arrays.asList(11L, 13L, 17L, 19L, 23L, 29L));
        pGen.generatePrimes();
        assertIterableEquals(expected, pGen.getPrimes());
    }
    @Test
    public void primesFrom30To10() {
        try {
            PrimeGenerator pGen = new PrimeGenerator(30, 10);
            fail("Wrong input values");
        }
        catch (RuntimeException ex) {
            assertEquals("Wrong input values: from=30 to=10", ex.getMessage());
        }
    }
    @Test
    public void primesFromNeg10To10() {
        try {
            PrimeGenerator pGen = new PrimeGenerator(-10, 10);
            fail("Wrong input values");
        } catch (RuntimeException ex) {
            assertEquals("Wrong input values: from=-10 to=10", ex.getMessage());
        }
    }
    @Test
    public void primesFromNeg20ToNeg10() {
        try {
            PrimeGenerator pGen = new PrimeGenerator(-20, -10);
            fail("Wrong input values");
        } catch (RuntimeException ex) {
            assertEquals("Wrong input values: from=-20 to=-10", ex.getMessage());
        }
    }
}