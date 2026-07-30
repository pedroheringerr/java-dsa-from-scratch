import java.util.Scanner;

/** BuscaExaustiva */
public class BuscaExaustiva {
  public static void main(String[] args) {
    // Declaração de variáveis
    Scanner leitor = new Scanner(System.in);
    int[] vetor = new int[10000000];
    int valor = 0;

    // Preenchimento aleatório do vetor
    for (int i = 0; i < vetor.length; i++) {
      vetor[i] = (int) (vetor.length * Math.random());
    }

    // Realização de buscas
    while (valor != -1) {
      System.out.println("Digite um valor a ser buscado: ");
      valor = leitor.nextInt();

      for (int i = 0; i < vetor.length; i++) {
        if (vetor[i] == valor) {
          System.out.println("ACHEI PORRA !!!! " + i);
          break;
        }
      }
    }

    leitor.close();
  }
}
