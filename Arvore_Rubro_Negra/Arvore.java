public class Arvore {
  // Propriedades da classe
  private No raiz = null;

  // Métodos da classe
  private No rotacionarEsquerda(No raiz) {
    No novaRaiz = raiz.getDireita();
    raiz.setDireita(novaRaiz.getEsquerda());
    novaRaiz.setEsquerda(raiz);
    novaRaiz.setVermelho(raiz.isVermelho());
    raiz.setVermelho(true);
    return novaRaiz;
  }

  private No rotacionarDireita(No raiz) {
    No novaRaiz = raiz.getEsquerda();
    raiz.setEsquerda(novaRaiz.getDireita());
    novaRaiz.setDireita(raiz);
    novaRaiz.setVermelho(raiz.isVermelho());
    raiz.setVermelho(true);
    return novaRaiz;
  }

  private void subirVermelho(No raiz) {
    raiz.setVermelho(true);
    raiz.getEsquerda().setVermelho(false);
    raiz.getDireita().setVermelho(false);
  }

  private boolean isVermelho(No raiz) {
    return (raiz == null) ? false : raiz.isVermelho();
  }

  public void inserir(int numero) {
    raiz = inserir(raiz, numero);
  }

  private No inserir(No raiz, int numero) {
    // Cenário fácil: árvore vazia
    if (raiz == null) {
      return new No(numero, true, null, null);
    }

    // Cenário difícil: árvore NÃO vazia
    if (raiz.getNumero() > numero) {
      raiz.setEsquerda(inserir(raiz.getEsquerda(), numero));
    } else {
      raiz.setDireita(inserir(raiz.getDireita(), numero));
    }

    // Correções de balanceamento
    if (!isVermelho(raiz.getEsquerda()) && isVermelho(raiz.getDireita())) {
      raiz = rotacionarEsquerda(raiz);
    }

    if (isVermelho(raiz.getEsquerda()) && isVermelho(raiz.getEsquerda().getEsquerda())) {
      raiz = rotacionarDireita(raiz);
    }

    if (isVermelho(raiz.getEsquerda()) && isVermelho(raiz.getDireita())) {
      subirVermelho(raiz);
    }

    return raiz;
  }

  public void imprimir() {
    imprimir(raiz, "");
  }

  private void imprimir(No raiz, String indentacao) {
    if (raiz == null) return;

    System.out.println(indentacao + raiz.getNumero());
    imprimir(raiz.getEsquerda(), indentacao + "---");
    imprimir(raiz.getDireita(), indentacao + "---");
  }
}
