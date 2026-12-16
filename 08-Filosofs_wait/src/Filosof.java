import java.util.concurrent.ThreadLocalRandom;

public class Filosof extends Thread {

    private final int numero;
    private Forquilla forquillaDreta;
    private Forquilla forquillaEsquerra;
    private int gana = 0;

    public Filosof(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public Forquilla getForquillaDreta() {
        return forquillaDreta;
    }

    public void setForquillaDreta(Forquilla forquillaDreta) {
        this.forquillaDreta = forquillaDreta;
    }

    public Forquilla getForquillaEsquerra() {
        return forquillaEsquerra;
    }

    public void setForquillaEsquerra(Forquilla forquillaEsquerra) {
        this.forquillaEsquerra = forquillaEsquerra;
    }

    public int getGana() {
        return gana;
    }

     private void esperar(int minMs, int maxMs) throws InterruptedException {
        Thread.sleep(ThreadLocalRandom.current().nextInt(minMs, maxMs + 1));
    }

    public void pensar() throws InterruptedException {
        System.out.println("Fil" + numero + " pensant");
        esperar(1000, 2000);
    }

    public void menjar() throws InterruptedException {
        while (!agafarForquilles()) {
            esperar(500, 1000);
        }
        System.out.println("Fil" + numero + " menja");
        esperar(1000, 2000);
        gana++;
        dixarForquilles();
        System.out.println("Fil" + numero + " ha acabat de menjar");
    }

    public boolean agafarForquilles() throws InterruptedException {
        System.out.println("Fil" + numero + " intenta agafar forquilla esquerra");
        agafarForquillaEsquerra();
        if (!agafarForquillaDreta()) {
            forquillaEsquerra.deixar(numero);
            return false;
        }
        System.out.println("Fil" + numero + " té forquilles esq("
                + forquillaEsquerra.getNumero() + ") dreta("
                + forquillaDreta.getNumero() + ") i gana:" + gana);
        return true;
    }

    public void agafarForquillaEsquerra() throws InterruptedException {
        forquillaEsquerra.agafar(numero, "esq");
    }

    public boolean agafarForquillaDreta() {
        return forquillaDreta.intentarAgafar(numero);
    }

    public void dixarForquilles() {
        forquillaEsquerra.deixar(numero);
        forquillaDreta.deixar(numero);
    }

    @Override
    public void run() {
        try {
            while (!isInterrupted()) {
                pensar();
                menjar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    

}