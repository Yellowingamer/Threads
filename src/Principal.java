import java.util.Random;

public class Principal {

    private static final int MIDA = 10000;
    private static final int NUM_FILS = 5;
    private static final int TRAM = MIDA / NUM_FILS;
    private static final double EPSILON = 1e-9;

    public static void main(String[] args) throws InterruptedException {
        int[] array = new int[MIDA];
        Random random = new Random();
        for (int i = 0; i < MIDA; i++) {
            array[i] = random.nextInt(10) + 1;
        }

        Mitjana[] fils = new Mitjana[NUM_FILS];
        for (int i = 0; i < NUM_FILS; i++) {
            fils[i] = new Mitjana(array, i * TRAM, (i + 1) * TRAM);
            fils[i].start();
        }
        for (Mitjana fil : fils) {
            fil.join();
        }

        double sumaParcials = 0;
        for (Mitjana fil : fils) {
            sumaParcials += fil.getResultat();
        }
        double mitjanaMultifil = sumaParcials / NUM_FILS;

        long suma = 0;
        for (int valor : array) {
            suma += valor;
        }
        double mitjanaPrincipal = (double) suma / MIDA;

        System.out.println("Mitjana amb 5 fils:       " + mitjanaMultifil);
        System.out.println("Mitjana al fil principal: " + mitjanaPrincipal);
        System.out.println(Math.abs(mitjanaMultifil - mitjanaPrincipal) < EPSILON
                ? "Els resultats coincideixen."
                : "Els resultats NO coincideixen.");
    }
}