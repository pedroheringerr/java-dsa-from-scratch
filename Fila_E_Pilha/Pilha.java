public class Pilha {
  // Propriedades da classe
  private No cabeca = null;

  // Métodos da classe
  public void push(int numero) {
    cabeca = new No(numero, cabeca);
  }

  public void pop(int numero) {
    // Caso muito fácil: pilha vazia
    if (cabeca == null) {
      return;
    }

    // Caso fácil: excluir o último que entrou
    System.out.println(cabeca.getNumero());
    cabeca = cabeca.getProximo();
  }
}
