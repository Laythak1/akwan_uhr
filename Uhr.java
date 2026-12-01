/**
 * Klasse Uhr
 * Thema: 12. Uhr (inkl. Parameterpruefung & Fehlerkorrektur)
 */
public class Uhr {
    // Eigenschaften (Attribute)
    private String marke = "UNKN";
    private int durchmesser = 1;
    private boolean digital = false;

    // Standard-Default-Konstruktor
    public Uhr() {
        setDigital(false);
        setMarke("UNKN");
        setDurchmesser(10);
    }

    // Vollstaendiger Konstruktor (zuerst digital setzen wegen der Pruefung!)
    public Uhr(String marke, int durchmesser, boolean digital) {
        setDigital(digital);
        setMarke(marke);
        setDurchmesser(durchmesser);
    }

    // Ueberladene Konstruktoren
    public Uhr(String marke, int durchmesser) {
        setDigital(false);
        setMarke(marke);
        setDurchmesser(durchmesser);
    }

    public Uhr(String marke, boolean digital) {
        setDigital(digital);
        setMarke(marke);
        if (digital == true) {
            setDurchmesser(1);
        } else {
            setDurchmesser(10);
        }
    }

    public Uhr(String marke) {
        setDigital(false);
        setMarke(marke);
        setDurchmesser(10);
    }

    // Substring-Methoden (Thema 12)
    public String getLand() {
        int pos = marke.indexOf(" ");
        if (pos != -1) {
            return marke.substring(0, pos);
        } else {
            System.out.println("Fehler: kein Leerzeichen in der Marke vorhanden!");
            return marke;
        }
    }

    public String getMarke() {
        int pos = marke.indexOf(" ");
        if (pos != -1) {
            return marke.substring(pos + 1);
        } else {
            return marke;
        }
    }

    // Get-Methoden
    public int getDurchmesser() {
        return durchmesser;
    }

    public boolean getDigital() {
        return digital;
    }

    // Set-Methoden
    public void setMarke(String marke) {
        this.marke = marke;
    }

    public void setDigital(boolean digital) {
        this.digital = digital;
    }

    // Thema 13 & 16b: Parameterpruefung mit Korrektur auf naechstgueltigen Grenzwert
    public void setDurchmesser(int durchmesser) {
        if (digital == true) {
            // Digitaluhr: 1 bis 60 mm
            if (durchmesser >= 1 && durchmesser <= 60) {
                this.durchmesser = durchmesser;
            } else {
                System.out.println("Fehler: Durchmesser bei Digitaluhr muss zwischen 1 und 60 liegen!");
                if (durchmesser < 1) {
                    this.durchmesser = 1;
                } else {
                    this.durchmesser = 60;
                }
            }
        } else {
            // Analoge Uhr: 10 bis 100 mm
            if (durchmesser >= 10 && durchmesser <= 100) {
                this.durchmesser = durchmesser;
            } else {
                System.out.println("Fehler: Durchmesser bei analoger Uhr muss zwischen 10 und 100 liegen!");
                if (durchmesser < 10) {
                    this.durchmesser = 10;
                } else {
                    this.durchmesser = 100;
                }
            }
        }
    }

    // Print-Methode (Thema 11)
    public void printUhr() {
        if (digital == true) {
            System.out.println(marke + " Uhr: " + durchmesser + " mm - ist digital");
        } else {
            System.out.println(marke + " Uhr: " + durchmesser + " mm - ist nicht digital");
        }
    }
}