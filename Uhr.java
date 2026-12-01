/**
 * Klasse Uhr
 * Thema: 12. Uhr
 */
public class Uhr {
    // Eigenschaften (Attribute)
    private String marke = "UNKN";
    private int durchmesser = 0;
    private boolean digital = false;

    // Get-Methoden
    public String getMarke() {
        return marke;
    }

    public int getDurchmesser() {
        return durchmesser;
    }

    public boolean getDigital() {
        return digital;
    }

    // Set-Methoden
    public void setMarke(String neuMarke) {
        marke = neuMarke;
    }

    public void setDurchmesser(int neuDurchmesser) {
        durchmesser = neuDurchmesser;
    }

    public void setDigital(boolean neuDigital) {
        digital = neuDigital;
    }
}