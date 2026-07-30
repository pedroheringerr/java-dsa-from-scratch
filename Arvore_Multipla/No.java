public class No {
  // Propriedades da classe
  private int[] chaves = null;
  private No[] filhos = null;
  private int qtdChaves = 0;
  private boolean folha = true;

  // Método construtor cheio da classe
  public No(int grauDaArvore) {
    chaves = new int[grauDaArvore];
    filhos = new No[grauDaArvore + 1];
  }

  // Métodos de acesso da classe
  public int[] getChaves() {
    return chaves;
  }

  public void setChaves(int[] chaves) {
    this.chaves = chaves;
  }

  public No[] getFilhos() {
    return filhos;
  }

  public void setFilhos(No[] filhos) {
    this.filhos = filhos;
  }

  public int getQtdChaves() {
    return qtdChaves;
  }

  public void setQtdChaves(int qtdChaves) {
    this.qtdChaves = qtdChaves;
  }

  public boolean isFolha() {
    return folha;
  }

  public void setFolha(boolean folha) {
    this.folha = folha;
  }

  // Métodos da classe
  public int getChave(int indice) {
    return chaves[indice];
  }

  public void setChave(int indice, int valor) {
    chaves[indice] = valor;
  }

  public No getFilho(int indice) {
    return filhos[indice];
  }

  public void setFilho(int indice, No filho) {
    filhos[indice] = filho;
  }

  public boolean estaCheia() {
    return (getQtdChaves() == chaves.length);
  }

  public void inserir(int numero, No filho) {
    int indice = 0;

    for (int i = getQtdChaves() - 1; i >= 0; i--) {
      if (numero > getChave(i)) {
        indice = (i + 1);
        break;
      }
      chaves[i + 1] = chaves[i];
      filhos[i + 2] = filhos[i + 1];
    }

    chaves[indice] = numero;
    filhos[indice + 1] = filho;

    qtdChaves++;
  }

  public String imprimirChaves() {
    String retorno = "";
    for (int i = 0; i < getQtdChaves(); i++) {
      retorno += ", " + getChave(i);
    }
    retorno = retorno.substring(2);

    return retorno;
  }
}
