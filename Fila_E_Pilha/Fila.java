public class Fila {
  // Propriedades da classe
  private No cabeca = null;

  // Métodos da classe
  public void entrar(int numero) {
    cabeca = new No(numero, cabeca);
  }

  public void sair() {
    // Caso muito fácil: fila vazia
    if (cabeca == null) {
      return;
    }

    // Caso fácil: só tem 1 único nó na fila
    if (cabeca.getProximo() == null) {
      System.out.println(cabeca.getNumero());
      cabeca = null;
      return;
    }

    // Caso difícil: fila NÃO vazia, procurar o penúltimo
    No ponteiro = cabeca;
    while (ponteiro.getProximo().getProximo() != null) {
      ponteiro = ponteiro.getProximo();
    }
    System.out.println(ponteiro.getProximo().getNumero());
    ponteiro.setProximo(null);
  }
}
