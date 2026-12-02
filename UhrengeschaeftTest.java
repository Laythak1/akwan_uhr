import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * JUnit-Testklasse UhrengeschaeftTest
 * Thema: 17_Association
 */
public class UhrengeschaeftTest
{
    @Test
    public void testKonstruktor()
    {
        Uhrengeschaeft g1 = new Uhrengeschaeft();
        assertEquals("SuperUhrengeschaeft", g1.getName());

        Uhrengeschaeft g2 = new Uhrengeschaeft("Juwelier Zeitlos");
        assertEquals("Juwelier Zeitlos", g2.getName());
    }

    @Test
    public void testAnzUhr()
    {
        Uhrengeschaeft g = new Uhrengeschaeft();
        assertEquals(0, g.anzUhr());

        g.hinzufugen(new Uhr("Schweiz Swatch", 38, false));
        assertEquals(1, g.anzUhr());

        g.hinzufugen(new Uhr("Japan Casio", 42, true));
        assertEquals(2, g.anzUhr());

        g.hinzufugen(new Uhr("Schweiz Rolex", 40, false));
        assertEquals(3, g.anzUhr());

        // 4. Hinzufuegen darf die Anzahl nicht erhoehen
        g.hinzufugen(new Uhr("USA Timex", 30, true));
        assertEquals(3, g.anzUhr());
    }

    @Test
    public void testAnzDigital()
    {
        Uhrengeschaeft g = new Uhrengeschaeft();
        assertEquals(0, g.anzDigital());

        g.hinzufugen(new Uhr("Schweiz Swatch", 38, false));
        assertEquals(0, g.anzDigital());

        g.hinzufugen(new Uhr("Japan Casio", 40, true));
        assertEquals(1, g.anzDigital());

        Uhrengeschaeft gAllDigital = new Uhrengeschaeft();
        gAllDigital.hinzufugen(new Uhr("A", 20, true));
        gAllDigital.hinzufugen(new Uhr("B", 30, true));
        gAllDigital.hinzufugen(new Uhr("C", 40, true));
        assertEquals(3, gAllDigital.anzDigital());
    }

    @Test
    public void testMinDurchmesser()
    {
        Uhrengeschaeft g = new Uhrengeschaeft();
        assertEquals(999999, g.minDurchmesser());

        // Min an Position 1
        g.hinzufugen(new Uhr("A", 20, false));
        g.hinzufugen(new Uhr("B", 40, false));
        g.hinzufugen(new Uhr("C", 50, false));
        assertEquals(20, g.minDurchmesser());

        // Min an Position 2
        Uhrengeschaeft g2 = new Uhrengeschaeft();
        g2.hinzufugen(new Uhr("A", 40, false));
        g2.hinzufugen(new Uhr("B", 15, false));
        g2.hinzufugen(new Uhr("C", 50, false));
        assertEquals(15, g2.minDurchmesser());
    }

    @Test
    public void testMaxDurchmesser()
    {
        Uhrengeschaeft g = new Uhrengeschaeft();
        assertEquals(-9999, g.maxDurchmesser());

        // Max an Position 3
        g.hinzufugen(new Uhr("A", 20, false));
        g.hinzufugen(new Uhr("B", 30, false));
        g.hinzufugen(new Uhr("C", 60, false));
        assertEquals(60, g.maxDurchmesser());
    }

    @Test
    public void testMaxDurchmesserOhneDigital()
    {
        Uhrengeschaeft g = new Uhrengeschaeft();
        assertEquals(-9999, g.maxDurchmesserOhneDigital());

        // Nur digitale Uhren
        Uhrengeschaeft gDig = new Uhrengeschaeft();
        gDig.hinzufugen(new Uhr("Dig1", 30, true));
        gDig.hinzufugen(new Uhr("Dig2", 40, true));
        assertEquals(-9999, gDig.maxDurchmesserOhneDigital());

        // Gemischt: groesste Uhr insgesamt ist digital (50 mm), groesste analoge ist 40 mm
        Uhrengeschaeft gMixed = new Uhrengeschaeft();
        gMixed.hinzufugen(new Uhr("Analog1", 35, false));
        gMixed.hinzufugen(new Uhr("DigitalBig", 50, true));
        gMixed.hinzufugen(new Uhr("Analog2", 40, false));
        assertEquals(40, gMixed.maxDurchmesserOhneDigital());
    }
}