public class Barbeiro implements Runnable {

    private final Barbearia barbearia;

    public Barbeiro(Barbearia barbearia) {
        this.barbearia = barbearia;
    }

    @Override
    public void run() {
        System.out.println("[Barbeiro] Abriu a barbearia. Aguardando clientes...");

        while (true) {
            try {
                barbearia.barbeiroDorme();
                cortarCabelo();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println("[Barbeiro] Encerrando o expediente.");
                break;
            }
        }
    }

    private void cortarCabelo() throws InterruptedException {
        System.out.println("[Barbeiro] ✂️  Cortando cabelo...");
        Thread.sleep((long) (Math.random() * 2000) + 1000);
        System.out.println("[Barbeiro] ✅  Corte finalizado!");
    }
}