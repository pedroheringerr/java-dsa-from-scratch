public class Produtor extends Thread {
  // Propriedades da classe
  private Deque objDeque = null;
  private int numero = 0;

  public Produtor(Deque objDeque) {
    this.objDeque = objDeque;
  }

  // Método de execução paralela da classe
  public void run() {
    while (true) {
      boolean sorteio = (((int) (10 * Math.random())) < 7);
      numero++;
      objDeque.entrar(numero + (sorteio ? 0 : 1000), sorteio);
      try {
        sleep(1000);
      } catch (Exception e) {
      }
    }
  }
}
