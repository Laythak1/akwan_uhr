import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Vollstaendiger JUnit Test fuer Klasse Uhr.
 */
public class UhrTest {

    @Test
    public void testSubString() {
        Uhr u = new Uhr("Schweiz Swatch", 38, false);
        assertEquals("Schweiz", u.getLand());
        assertEquals("Swatch", u.getMarke());
    }

    @Test
    public void testDigitalGueltig() {
        Uhr u = new Uhr("Japan Casio", 40, true);
        assertEquals(40, u.getDurchmesser());
    }

    @Test
    public void testDigitalZuKlein() {
        Uhr u = new Uhr("Japan Casio", -5, true);
        assertEquals(1, u.getDurchmesser()); // Korrektur auf 1
    }

    @Test
    public void testDigitalZuGross() {
        Uhr u = new Uhr("Japan Casio", 80, true);
        assertEquals(60, u.getDurchmesser()); // Korrektur auf 60
    }

    @Test
    public void testAnalogGueltig() {
        Uhr u = new Uhr("Schweiz Rolex", 42, false);
        assertEquals(42, u.getDurchmesser());
    }

    @Test
    public void testAnalogZuKlein() {
        Uhr u = new Uhr("Schweiz Rolex", 5, false);
        assertEquals(10, u.getDurchmesser()); // Korrektur auf 10
    }

    @Test
    public void testAnalogZuGross() {
        Uhr u = new Uhr("Schweiz Rolex", 150, false);
        assertEquals(100, u.getDurchmesser()); // Korrektur auf 100
    }
}
