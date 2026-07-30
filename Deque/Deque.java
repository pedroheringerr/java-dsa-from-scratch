public class Deque {
  // Propriedades da classe
  private No filaNormal = null;
  private No filaPreferencial = null;

  // Métodos da classe
  public void entrar(int numero, boolean normal) {
    if (normal) {
      filaNormal = new No(numero, filaNormal);
    } else {
      filaPreferencial = new No(numero, filaPreferencial);
    }
  }

  private int contadorAtendimento = 0;

  public void atender() {
    // Cenário MUITO fácil: ambas filas vazias
    if (filaNormal == null && filaPreferencial == null) {
      System.out.println("Vá tomar um café!");
      return;
    }

    // Escolha da fila
    No ponteiro = null;
    if (filaNormal == null) {
      ponteiro = filaPreferencial;
    } else if (filaPreferencial == null) {
      ponteiro = filaNormal;
    } else {
      if (contadorAtendimento == 3) {
        ponteiro = filaNormal;
        contadorAtendimento = 0;
      } else {
        ponteiro = filaPreferencial;
        contadorAtendimento++;
      }
    }

    // Cenário de atendimento para um único nó da fila
    if (ponteiro.getProximo() == null) {
      System.out.println(ponteiro.getNumero());
      if (ponteiro.equals(filaNormal)) {
        filaNormal = null;
      } else {
        filaPreferencial = null;
      }
      return;
    }

    // Cenário de atendimento para o último nó da fila selecionada
    while (ponteiro.getProximo().getProximo() != null) {
      ponteiro = ponteiro.getProximo(); // Parar no penúltimo
    }
    System.out.println(ponteiro.getProximo().getNumero());
    ponteiro.setProximo(null);
  }
}
