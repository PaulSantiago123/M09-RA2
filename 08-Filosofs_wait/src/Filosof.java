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

    public void setForq tuillaDreta(Forquilla forquillaDreta) {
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

}