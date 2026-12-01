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
        Uhr u = new Uhr("Casio", 42, true);
        assertEquals("Casio", u.getMarke());
        assertEquals(42, u.getDurchmesser());
        assertEquals(true, u.getDigital());
    }

    @Test
    public void testSetMethoden() {
        Uhr u = new Uhr();
        u.setMarke("Rolex");
        u.setDurchmesser(40);
        u.setDigital(false);
        assertEquals("Rolex", u.getMarke());
        assertEquals(40, u.getDurchmesser());
        assertEquals(false, u.getDigital());
    }
}