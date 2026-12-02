/**
 * Klasse Uhrengeschaeft
 * Thema: 17_Association
 */
public class Uhrengeschaeft {
    // Attribute
    private String name;
    private Uhr uhr0;
    private Uhr uhr1;
    private Uhr uhr2;

    // Parameterloser Konstruktor
    public Uhrengeschaeft() {
        setName("SuperUhrengeschaeft");
        this.uhr0 = null;
        this.uhr1 = null;
        this.uhr2 = null;
    }

    // Konstruktor mit Name
    public Uhrengeschaeft(String name) {
        setName(name);
        this.uhr0 = null;
        this.uhr1 = null;
        this.uhr2 = null;
    }

    // Getter und Setter fuer name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Fuegt das uebergebene Objekt am ersten freien Platz ein
    public void hinzufugen(Uhr neu) {
        if (uhr0 == null) {
            uhr0 = neu;
        } else if (uhr1 == null) {
            uhr1 = neu;
        } else if (uhr2 == null) {
            uhr2 = neu;
        } else {
            System.out.println("Fehler: Uhrengeschaeft ist voll (maximal 3 Uhren)!");
        }
    }

    // Gibt den Namen und alle gespeicherten Uhren aus
    public void printUhrengeschaeft() {
        System.out.println("Uhrengeschaeft: " + name);
        if (uhr0 != null) {
            uhr0.printUhr();
        }
        if (uhr1 != null) {
            uhr1.printUhr();
        }
        if (uhr2 != null) {
            uhr2.printUhr();
        }
    }

    // Anzahl der gespeicherten Uhren
    public int anzUhr() {
        int anzahl = 0;
        if (uhr0 != null) {
            anzahl++;
        }
        if (uhr1 != null) {
            anzahl++;
        }
        if (uhr2 != null) {
            anzahl++;
        }
        return anzahl;
    }

    // Anzahl der Digitaluhren
    public int anzDigital() {
        int anzahl = 0;
        if (uhr0 != null && uhr0.getDigital() == true) {
            anzahl++;
        }
        if (uhr1 != null && uhr1.getDigital() == true) {
            anzahl++;
        }
        if (uhr2 != null && uhr2.getDigital() == true) {
            anzahl++;
        }
        return anzahl;
    }

    // Kleinster Durchmesser aller gespeicherten Uhren (999999 wenn leer)
    public int minDurchmesser() {
        if (anzUhr() == 0) {
            return 999999;
        }
        int min = 999999;
        if (uhr0 != null && uhr0.getDurchmesser() < min) {
            min = uhr0.getDurchmesser();
        }
        if (uhr1 != null && uhr1.getDurchmesser() < min) {
            min = uhr1.getDurchmesser();
        }
        if (uhr2 != null && uhr2.getDurchmesser() < min) {
            min = uhr2.getDurchmesser();
        }
        return min;
    }

    // Groesster Durchmesser aller gespeicherten Uhren (-9999 wenn leer)
    public int maxDurchmesser() {
        if (anzUhr() == 0) {
            return -9999;
        }
        int max = -9999;
        if (uhr0 != null && uhr0.getDurchmesser() > max) {
            max = uhr0.getDurchmesser();
        }
        if (uhr1 != null && uhr1.getDurchmesser() > max) {
            max = uhr1.getDurchmesser();
        }
        if (uhr2 != null && uhr2.getDurchmesser() > max) {
            max = uhr2.getDurchmesser();
        }
        return max;
    }

    // Groesster Durchmesser unter den analogen Uhren (digital == false)
    public int maxDurchmesserOhneDigital() {
        int max = -9999;
        if (uhr0 != null && uhr0.getDigital() == false) {
            if (uhr0.getDurchmesser() > max) {
                max = uhr0.getDurchmesser();
            }
        }
        if (uhr1 != null && uhr1.getDigital() == false) {
            if (uhr1.getDurchmesser() > max) {
                max = uhr1.getDurchmesser();
            }
        }
        if (uhr2 != null && uhr2.getDigital() == false) {
            if (uhr2.getDurchmesser() > max) {
                max = uhr2.getDurchmesser();
            }
        }
        return max;
    }
}