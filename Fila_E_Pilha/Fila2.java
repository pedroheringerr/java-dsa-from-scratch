public class Fila2 {
  private No cabeca;

  public void entrar(int num) {
    if (cabeca == null) {
      cabeca = new No(num, null);
      return;
    }
    if (cabeca.getProximo() == null) {
      cabeca.setProximo(new No(num, null));
    }

    No ponteiro = cabeca;
    while (cabeca.getProximo().getProximo() != null) {
      ponteiro = ponteiro.getProximo();
    }

    ponteiro.getProximo().setProximo(new No(num, null));
  }

  public void sair() {
    if (cabeca == null) {
      return;
    }
    System.out.println(cabeca.getNumero());
    cabeca = cabeca.getProximo();
  }
}
