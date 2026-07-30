public class Principal {
  public static void main(String[] args) {
    Arvore objArvore = new Arvore(15);

    for (int i = 0; i < 1000; i++) {
      objArvore.inserir(i);
    }

    objArvore.imprimir();
  }
}
