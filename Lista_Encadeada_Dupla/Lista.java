public class Lista {
  // Propriedades da classe
  private No cabeca = null;

  // Métodos da classe
  public void inserir(int numero) {
    // Caso muito fácil: lista vazia
    if (cabeca == null) {
      cabeca = new No(numero, null, null);
      return;
    }

    // Caso médio fácil: lista NÃO vazia
    No novoNo = new No(numero, null, cabeca);
    cabeca.setAnterior(novoNo);
    cabeca = novoNo;
  }

  public void imprimir() {
    No ponteiro = cabeca;
    while (ponteiro != null) {
      System.out.println(ponteiro.getNumero());
      ponteiro = ponteiro.getProximo();
    }
  }

  public void excluir(int numero) {
    // Caso MUITO fácil: lista vazia
    if (cabeca == null) {
      return;
    }

    // Caso fácil: excluir o primeiro
    if (cabeca.getNumero() == numero) {
      cabeca = cabeca.getProximo();
      if (cabeca != null) { // Proteção para o único
        cabeca.setAnterior(null);
      }
      return;
    }

    // Caso difícil: procurar o nó para excluir
    No ponteiro = cabeca;
    while (ponteiro != null) {
      if (ponteiro.getNumero() == numero) {
        break;
      }
      ponteiro = ponteiro.getProximo();
    }

    // Caso médio: não encontrei
    if (ponteiro == null) {
      return;
    }

    // Caso difícil: excluir o nó encontrado
    ponteiro.getAnterior().setProximo(ponteiro.getProximo());
    if (ponteiro.getProximo() != null) {
      ponteiro.getProximo().setAnterior(ponteiro.getAnterior());
    }
  }
}
