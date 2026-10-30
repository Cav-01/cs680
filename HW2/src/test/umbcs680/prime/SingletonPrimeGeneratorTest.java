package umbcs680.prime;

import java.util.LinkedList;
import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class SingletonPrimeGeneratorTest {

    @Test
    public void Instance1SameAsInstance2() {
        SingletonPrimeGenerator instance1 = SingletonPrimeGenerator.getInstance(5, 10);
        SingletonPrimeGenerator instance2 = SingletonPrimeGenerator.getInstance(10, 20);
        assertSame(instance1, instance2);
    }
    @Test
    public void generatePrimesTwiceDoesNotCreateDuplicates() {
        SingletonPrimeGenerator instance = SingletonPrimeGenerator.getInstance(1, 10);
        instance.generatePrimes();
        instance.generatePrimes();
        LinkedList<Long> expected = new LinkedList<>(Arrays.asList(2L, 3L, 5L, 7L));
        assertIterableEquals(expected, instance.getPrimes());
    }

    @Test
    public void primesFrom24To28() {
        SingletonPrimeGenerator pGen = SingletonPrimeGenerator.getInstance(24, 28);
        LinkedList<Long> expected = new LinkedList<>();
        pGen.generatePrimes();
        assertIterableEquals(expected, pGen.getPrimes());
    }
    @Test
    public void primesFrom10To30() {
        SingletonPrimeGenerator pGen = SingletonPrimeGenerator.getInstance(10, 30);
        LinkedList<Long> expected = new LinkedList<>(Arrays.asList(11L, 13L, 17L, 19L, 23L, 29L));
        pGen.generatePrimes();
        assertIterableEquals(expected, pGen.getPrimes());
    }
    @Test
    public void primesFrom30To10() {
        try {
            SingletonPrimeGenerator pGen = SingletonPrimeGenerator.getInstance(30, 10);
            fail("Wrong input values");
        }
        catch (RuntimeException ex) {
            assertEquals("Wrong input values: from=30 to=10", ex.getMessage());
        }
    }
    @Test
    public void primesFromNeg10To10() {
        try {
            SingletonPrimeGenerator pGen = SingletonPrimeGenerator.getInstance(-10, 10);
            fail("Wrong input values");
        } catch (RuntimeException ex) {
            assertEquals("Wrong input values: from=-10 to=10", ex.getMessage());
        }
    }
    @Test
    public void primesFromNeg20ToNeg10() {
        try {
            SingletonPrimeGenerator pGen = SingletonPrimeGenerator.getInstance(-20, -10);
            fail("Wrong input values");
        } catch (RuntimeException ex) {
            assertEquals("Wrong input values: from=-20 to=-10", ex.getMessage());
        }
    }
}