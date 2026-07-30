public class Principal {
  public static void main(String[] args) {
    System.out.println();

    Lista objLista = new Lista();

    for (int i = 0; i < 5; i++) {
      objLista.inserir(i);
    }
    objLista.excluir(5);
    objLista.imprimir();
  }
}
