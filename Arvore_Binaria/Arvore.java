public class Arvore {
  // Propriedades da classe
  private No raiz = null;

  // Métodos da classe
  public void inserir(int numero) {
    raiz = inserir(raiz, numero);
  }

  private No inserir(No raiz, int numero) {
    // Cenário fácil: árvore vazia
    if (raiz == null) {
      return new No(numero, null, null);
    }

    // Cenário difícil: árvore NÃO vazia
    if (numero < raiz.getNumero()) {
      raiz.setEsquerda(inserir(raiz.getEsquerda(), numero));
    } else {
      raiz.setDireita(inserir(raiz.getDireita(), numero));
    }

    return raiz;
  }

  public void procurar(int numero) {
    procurar(raiz, numero, 0);
  }

  private void procurar(No raiz, int numero, int contador) {
    // Cenário MUITO fácil: árvore vazia
    if (raiz == null) {
      System.out.println("NÃO achei mesmo depois de " + contador + " saltos!");
      return;
    }

    // Cenário fácil: dei muita sorte e o número procurado está na raiz
    if (raiz.getNumero() == numero) {
      System.out.println("ACHEI porra !!!! Depois de " + contador + " saltos!");
      return;
    }

    // Cenário difícil: tem de procurar
    if (numero < raiz.getNumero()) {
      procurar(raiz.getEsquerda(), numero, ++contador);
    } else {
      procurar(raiz.getDireita(), numero, ++contador);
    }
  }

  public void navegarEmOrdem() {
    System.out.print("Navegação em-ordem: ");
    navegarEmOrdem(raiz);
    System.out.println();
  }

  private void navegarEmOrdem(No raiz) {
    if (raiz == null) return;

    navegarEmOrdem(raiz.getEsquerda());
    System.out.print(raiz.getNumero() + ", ");
    navegarEmOrdem(raiz.getDireita());
  }
}
