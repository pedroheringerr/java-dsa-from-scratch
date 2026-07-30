public class Consumidor extends Thread {
  // Propriedades da classe
  private Deque objDeque = null;

  public Consumidor(Deque objDeque) {
    this.objDeque = objDeque;
  }

  // Método de execução paralela da classe
  public void run() {
    while (true) {
      objDeque.atender();
      int tempoAtendimento = (500 + (int) (1500 * Math.random()));
      try {
        sleep(tempoAtendimento);
      } catch (Exception e) {
      }
    }
  }
}
