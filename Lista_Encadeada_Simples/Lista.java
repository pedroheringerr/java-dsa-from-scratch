public class Lista {
  // Propriedades da classe
  private No cabeca = null;

  public Lista() {}

  // Métodos da classe
  public void inserir(int numero) {
    // Cenário fácil: lsita está vazia
    if (cabeca == null) {
      cabeca = new No(numero, null);
      return;
    }

    // Cenário difícil: lista NÃO está vazia
    No ponteiro = cabeca;
    while (ponteiro.getProximo() != null) {
      ponteiro = ponteiro.getProximo();
    }
    ponteiro.setProximo(new No(numero, null));
  }

  public void excluir(int numero) {
    // Cenário MUITO fácil: lista vazia
    if (cabeca == null) {
      return;
    }

    // Cenário fácil: excluir o primeiro nó da lista
    if (cabeca.getNumero() == numero) {
      cabeca = cabeca.getProximo();
      return;
    }

    // Cenário difícil: excluir no meio ou no final da lista
    No anterior = cabeca;
    while ((anterior.getProximo() != null) && (anterior.getProximo().getNumero() != numero)) {
      anterior = anterior.getProximo();
    }
    // Cenário de número não encontrado
    if (anterior.getProximo() == null) {
      return; // Cenário de número não encontrado
    }
    anterior.setProximo(anterior.getProximo().getProximo());
  }

  public void imprimir() {
    No ponteiro = cabeca;

    while (ponteiro != null) {
      System.out.println(ponteiro.getNumero());
      ponteiro = ponteiro.getProximo();
    }
  }
}
