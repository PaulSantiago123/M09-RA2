public class Forquilla {

    public static final int LLIURE = -1;
    private final int numero;
    private int propietari = LLIURE;

    public Forquilla(int numero) {
        this.numero = numero;
    }

    public int getNumero() {return numero;}

    public synchronized int getPropietari() {return propietari;}

    public synchronized void setPropietari(int propietari) {this.propietari = propietari;}

    public synchronized void agafar(int idFilosof, String lado) throws InterruptedException {
        while (propietari != LLIURE) {
            System.out.println("Fil" + idFilosof + " espera forquilla " + lado
                    + " en mans de:" + propietari);
            wait();
        }
        propietari = idFilosof;
    }

    public synchronized boolean intentarAgafar(int idFilosof) {
        if (propietari != LLIURE) {
            return false;
        }
        propietari = idFilosof;
        return true;
    }

    public synchronized void deixar(int idFilosof) {
        if (propietari == idFilosof) {
            propietari = LLIURE;
            notifyAll();
        }
    }
}