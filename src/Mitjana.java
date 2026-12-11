/** Fil que calcula la mitjana d'un tram de l'array. */
public class Mitjana extends Thread {

    private final int[] array;
    private final int inici; // inclosa
    private final int fi; // exclosa
    private double resultat;

    public Mitjana(int[] array, int inici, int fi) {
        this.array = array;
        this.inici = inici;
        this.fi = fi;
    }

    @Override
    public void run() {
        long suma = 0;
        for (int i = inici; i < fi; i++) {
            suma += array[i];
        }
        resultat = (double) suma / (fi - inici);
    }

    public double getResultat() {
        return resultat;
    }
}