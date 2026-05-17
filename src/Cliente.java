public class Cliente implements Runnable {

    private final int id;
    private final Barbearia barbearia;

    public Cliente(int id, Barbearia barbearia) {
        this.id = id;
        this.barbearia = barbearia;
    }

    @Override
    public void run() {
        try {
            System.out.println("[Cliente " + id + "] Chegou à barbearia.");

            boolean conseguiuLugar = barbearia.clienteTentaSentar(id);

            if (conseguiuLugar) {
                System.out.println("[Cliente " + id + "] 💈 Sendo atendido!");
            } else {
                System.out.println("[Cliente " + id + "] 🚶 Sala cheia, foi embora.");
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}