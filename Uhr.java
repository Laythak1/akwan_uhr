/**
 * Klasse Uhr
 * Thema: 12. Uhr (inkl. Substring getLand und getMarke)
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

    // Vollstaendiger Konstruktor (05 / 10)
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

    // Thema 12: Substring-Methoden

    // Liefert das Land (vor dem ersten Leerzeichen)
    public String getLand() {
        int pos = marke.indexOf(" ");
        if (pos != -1) {
            return marke.substring(0, pos);
        } else {
            System.out.println("Fehler: kein Leerzeichen in der Marke vorhanden!");
            return marke;
        }
    }

    // Liefert die eigentliche Marke (nach dem ersten Leerzeichen)
    public String getMarke() {
        int pos = marke.indexOf(" ");
        if (pos != -1) {
            return marke.substring(pos + 1);
        } else {
            return marke;
        }
    }

    public int getDurchmesser() {
        return durchmesser;
    }

    public boolean getDigital() {
        return digital;
    }

    // Set-Methoden mit this (10)
    public void setMarke(String marke) {
        this.marke = marke;
    }

    public void setDurchmesser(int durchmesser) {
        this.durchmesser = durchmesser;
    }

    public void setDigital(boolean digital) {
        this.digital = digital;
    }

    // Print-Methode (07 / 11)
    public void printUhr() {
        if (digital == true) {
            System.out.println(marke + " Uhr: " + durchmesser + " mm - ist digital");
        } else {
            System.out.println(marke + " Uhr: " + durchmesser + " mm - ist nicht digital");
        }
    }
}