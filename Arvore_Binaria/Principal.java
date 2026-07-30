import java.util.Scanner;

public class Principal {
  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    Arvore objArvore = new Arvore();
    int numero = 0;

    for (int i = 0; i < 100000000; i++) {
      objArvore.inserir((int) (100000000 * Math.random()));
    }

    do {
      System.out.print("Digite um número: ");
      numero = leitor.nextInt();

      objArvore.procurar(numero);
    } while (numero > 0);

    leitor.close();

    objArvore.navegarEmOrdem();
  }
}
