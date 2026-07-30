public class No {
  // Propriedades da classe
  private int numero = 0;
  private int altura = 0;
  private No esquerda = null;
  private No direita = null;

  // Métodos construtores da classe
  public No() {}

  public No(int numero, int altura, No esquerda, No direita) {
    this.numero = numero;
    this.altura = altura;
    this.esquerda = esquerda;
    this.direita = direita;
  }

  // Métodos de acesso da classe
  public int getNumero() {
    return numero;
  }

  public void setNumero(int numero) {
    this.numero = numero;
  }

  public int getAltura() {
    return altura;
  }

  public void setAltura(int altura) {
    this.altura = altura;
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
