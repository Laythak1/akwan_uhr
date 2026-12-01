import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Test-Klasse fuer Uhr.
 */
public class UhrTest {

    @Test
    public void testStandardKonstruktor() {
        Uhr u = new Uhr();
        assertEquals("UNKN", u.getMarke());
        assertEquals(0, u.getDurchmesser());
        assertEquals(false, u.getDigital());
    }

    @Test
    public void testParameterKonstruktor() {
        Uhr u = new Uhr("Japan Casio", 42, true);
        assertEquals("Casio", u.getMarke());
        assertEquals(42, u.getDurchmesser());
        assertEquals(true, u.getDigital());
    }

    @Test
    public void testSubStringGueltig() {
        Uhr u = new Uhr("Schweiz Swatch", 38, false);
        assertEquals("Schweiz", u.getLand());
        assertEquals("Swatch", u.getMarke());
    }

    @Test
    public void testSubStringOhneLeerzeichen() {
        Uhr u = new Uhr("Rolex", 40, false);
        // Sollte ohne Leerzeichen den gesamten Text zurueckgeben
        assertEquals("Rolex", u.getLand());
        assertEquals("Rolex", u.getMarke());
    }
}