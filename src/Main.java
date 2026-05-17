public class Main {

    private static final int NUM_CADEIRAS = 5;
    private static final int NUM_CLIENTES = 15;

    public static void main(String[] args) throws InterruptedException {

        Barbearia barbearia = new Barbearia(NUM_CADEIRAS);

        Thread threadBarbeiro = new Thread(new Barbeiro(barbearia), "Barbeiro");
        threadBarbeiro.setDaemon(true);
        threadBarbeiro.start();

        Thread[] clientes = new Thread[NUM_CLIENTES];
        for (int i = 0; i < NUM_CLIENTES; i++) {
            clientes[i] = new Thread(new Cliente(i + 1, barbearia), "Cliente-" + (i + 1));
            clientes[i].start();
            Thread.sleep((long) (Math.random() * 800) + 200);
        }

        for (Thread cliente : clientes) {
            cliente.join();
        }

        System.out.println("\n[Main] Sem mais clientes. Barbeiro vai dormir... 💤");
        threadBarbeiro.interrupt(); // interrompe a thread do barbeiro
        threadBarbeiro.join();      // aguarda o barbeiro encerrar de vez
        System.out.println(" Barbearia fechada. Fim da simulação.");
    }
}