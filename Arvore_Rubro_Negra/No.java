public class No {
  private int numero = 0;
  private boolean vermelho = false;
  private No esquerda = null;
  private No direita = null;

  public No() {}

  public No(int numero, boolean vermelho, No esquerda, No direita) {
    this.numero = numero;
    this.vermelho = vermelho;
    this.esquerda = esquerda;
    this.direita = direita;
  }

  public int getNumero() {
    return numero;
  }

  public void setNumero(int numero) {
    this.numero = numero;
  }

  public boolean isVermelho() {
    return vermelho;
  }

  public void setVermelho(boolean vermelho) {
    this.vermelho = vermelho;
  }

  public No getEsquerda() {
    return esquerda;
  }

  public void setEsquerda(No esquerda) {
    this.esquerda = esquerda;
  }

  public No getDireita() {
    return direita;
  }

  public void setDireita(No direita) {
    this.direita = direita;
  }
}
