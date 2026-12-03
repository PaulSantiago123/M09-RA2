import java.util.Random;

public class Soci extends Thread {
    private Compte compte;
    private final float aportacio = 10f;
    private final int esperaMax = 100;
    private final Random random;
    private final int maxAnys = 10;

    public Soci() {
        this.compte = Compte.getInstance();
        this.random = new Random();
    }

    public Compte getCompte() {
        return compte;
    }

    @Override
    public void run() {
        for (int any = 0; any < maxAnys; any++) {
            for (int mes = 0; mes < 12; mes++) {
                if (mes % 2 == 0) {
                    compte.ingressar(aportacio);
                } else {
                    compte.retirar(aportacio);
                }

                try {
                    Thread.sleep(random.nextInt(esperaMax));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}