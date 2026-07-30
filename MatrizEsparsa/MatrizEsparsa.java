public class MatrizEsparsa {
  // Constantes da classe
  private static final int MODULO = 4;
  // Propriedades da classe
  private Diretor cabeca = null;

  // Métodos da classe
  private Diretor procurar(int numero) {
    int resto = numero % MODULO;

    // Procurando o resto
    Diretor ponteiroDiretor = cabeca;
    while (ponteiroDiretor != null) {
      if (ponteiroDiretor.getResto() == resto) {
        return ponteiroDiretor;
      }
      ponteiroDiretor = ponteiroDiretor.getProximoDiretor();
    }
    // Cria o resto se ele não existe
    cabeca = new Diretor(resto, null, cabeca);
    return cabeca;
  }

  public void inserir(int numero) {
    Diretor ponteiroDiretor = procurar(numero);
    ponteiroDiretor.setProximoNo(new No(numero, ponteiroDiretor.getProximoNo()));
  }

  public void imprimir() {
    Diretor ponteiroDiretor = cabeca;
    while (ponteiroDiretor != null) {
      System.out.print(ponteiroDiretor.getResto() + "\t");
      No ponteiroNo = ponteiroDiretor.getProximoNo();
      while (ponteiroNo != null) {
        System.out.print(ponteiroNo.getNumero() + ", ");
        ponteiroNo = ponteiroNo.getProximoNo();
      }
      ponteiroDiretor = ponteiroDiretor.getProximoDiretor();
      System.out.println();
    }
  }

  public void excluir(int numero) {
    Diretor ponteiroDiretor = procurar(numero);
    // Cenário muito fácil: lista vazia
    if (ponteiroDiretor.getProximoNo() == null) {
      return;
    }

    // Cenário fácil: excluir o primeiro
    if (ponteiroDiretor.getProximoNo().getNumero() == numero) {
      ponteiroDiretor.setProximoNo(ponteiroDiretor.getProximoNo().getProximoNo());
      return;
    }

    // Cenário difícil: excluir no meio da lista, procurar o anterior
    No ponteiroNo = ponteiroDiretor.getProximoNo();
    while (ponteiroNo.getProximoNo() != null) {
      if (ponteiroNo.getProximoNo().getNumero() == numero) {
        ponteiroNo.setProximoNo(ponteiroNo.getProximoNo().getProximoNo());

        return;
      }
      ponteiroNo = ponteiroNo.getProximoNo();
    }
  }
}
