/**
 * Klasse Formel12
 * Thema: 15_Formel
 */
public class Formel12 {

    // Berechnet die Formel fuer zwei Parameter: z = x*y + x + y
    public int berechne(int x, int y) {
        int z;
        z = x * y + x + y;
        return z;
    }

    // Ueberladene Methode mit drei Parametern
    public int berechne(int a, int b, int c) {
        int e;
        e = berechne(a, 3) + berechne(c, 5) + berechne(b, a);
        return e;
    }
}