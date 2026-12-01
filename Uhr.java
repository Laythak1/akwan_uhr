/**
 * Klasse Uhr
 * Thema: 12. Uhr
 */
public class Uhr
{
    // Eigenschaften (Attribute)
    private String marke = "UNKN";
    private int durchmesser = 0;
    private boolean digital = false;

    // Standard-Default-Konstruktor (05)
    public Uhr()
    {
        setMarke("UNKN");
        setDurchmesser(0);
        setDigital(false);
    }

    // Vollstaendiger Konstruktor mit allen 3 Parametern (05)
    public Uhr(String neuMarke, int neuDurchmesser, boolean neuDigital)
    {
        setMarke(neuMarke);
        setDurchmesser(neuDurchmesser);
        setDigital(neuDigital);
    }

    // Ueberladene Konstruktoren (Thema 08 & 09)
    public Uhr(String neuMarke, int neuDurchmesser)
    {
        setMarke(neuMarke);
        setDurchmesser(neuDurchmesser);
        setDigital(false);
    }

    public Uhr(String neuMarke, boolean neuDigital)
    {
        setMarke(neuMarke);
        setDurchmesser(0);
        setDigital(neuDigital);
    }

    public Uhr(String neuMarke)
    {
        setMarke(neuMarke);
        setDurchmesser(0);
        setDigital(false);
    }

    // Get-Methoden (03)
    public String getMarke()
    {
        return marke;
    }

    public int getDurchmesser()
    {
        return durchmesser;
    }

    public boolean getDigital()
    {
        return digital;
    }

    // Set-Methoden (03)
    public void setMarke(String neuMarke)
    {
        marke = neuMarke;
    }

    public void setDurchmesser(int neuDurchmesser)
    {
        durchmesser = neuDurchmesser;
    }

    public void setDigital(boolean neuDigital)
    {
        digital = neuDigital;
    }

    // Print-Methode (07)
    public void printUhr()
    {
        System.out.println(marke + " Uhr: " + durchmesser + " mm - " + digital);
    }
}