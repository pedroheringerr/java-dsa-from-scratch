public class Principal {
  public static void main(String[] args) {
    Fila objFila = new Fila();
    Fila2 objFila2 = new Fila2();
    Pilha objPilha = new Pilha();

    // for (int i = 0; i < 100000; i++) {
    //   objFila.entrar(i);
    // }
    // for (int i = 0; i < 100001; i++) {
    //   objFila.sair();
    // }

    System.out.println("===============================");
    for (int i = 0; i < 100000; i++) {
      objFila2.entrar(i);
    }
    for (int i = 0; i < 100001; i++) {
      objFila2.sair();
    }

    // System.out.println("===============================");
    // for (int i = 0; i < 100000; i++) {
    //   objPilha.push(i);
    // }
    // for (int i = 0; i < 100001; i++) {
    //   objPilha.pop(i);
    // }
  }
}
