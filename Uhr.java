/**
 * Klasse Uhr
 * Thema: 12. Uhr
 */
public class Uhr {
    // Eigenschaften (Attribute)
    private String marke = "UNKN";
    private int durchmesser = 0;
    private boolean digital = false;

    // Standard-Default-Konstruktor (05 / 09)
    public Uhr() {
        setMarke("UNKN");
        setDurchmesser(0);
        setDigital(false);
    }

    // Vollstaendiger Konstruktor (05 / 10 mit this)
    public Uhr(String marke, int durchmesser, boolean digital) {
        setMarke(marke);
        setDurchmesser(durchmesser);
        setDigital(digital);
    }

    // Ueberladene Konstruktoren (08 / 09)
    public Uhr(String marke, int durchmesser) {
        setMarke(marke);
        setDurchmesser(durchmesser);
        setDigital(false);
    }

    public Uhr(String marke, boolean digital) {
        setMarke(marke);
        setDurchmesser(0);
        setDigital(digital);
    }

    public Uhr(String marke) {
        setMarke(marke);
        setDurchmesser(0);
        setDigital(false);
    }

    // Get-Methoden (03)
    public String getMarke() {
        return marke;
    }

    public int getDurchmesser() {
        return durchmesser;
    }

    public boolean getDigital() {
        return digital;
    }

    // Set-Methoden mit 'this' (Thema 10)
    public void setMarke(String marke) {
        this.marke = marke;
    }

    public void setDurchmesser(int durchmesser) {
        this.durchmesser = durchmesser;
    }

    public void setDigital(boolean digital) {
        this.digital = digital;
    }

    // Print-Methode (07)
    public void printUhr() {
        System.out.println(marke + " Uhr: " + durchmesser + " mm - " + digital);
    }
}