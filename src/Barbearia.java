import java.util.concurrent.Semaphore;

public class Barbearia {

    private final int numCadeiras;
    private int clientesEsperando = 0;

    private final Semaphore customers;
    private final Semaphore barber;
    private final Semaphore mutex;

    public Barbearia(int numCadeiras) {
        this.numCadeiras = numCadeiras;
        this.customers   = new Semaphore(0);
        this.barber      = new Semaphore(0);
        this.mutex       = new Semaphore(1);
    }

    public void barbeiroDorme() throws InterruptedException {
        customers.acquire();
        mutex.acquire();
        clientesEsperando--;
        mutex.release();
        barber.release();
    }

    public boolean clienteTentaSentar(int id) throws InterruptedException {
        mutex.acquire();

        if (clientesEsperando < numCadeiras) {
            clientesEsperando++;
            System.out.println("[Cliente " + id + "] 💺 Sentou. Fila: " + clientesEsperando);
            customers.release();
            mutex.release();

            barber.acquire();
            return true;
        } else {
            mutex.release();
            return false;
        }
    }

    public int getNumCadeiras() { return numCadeiras; }
}