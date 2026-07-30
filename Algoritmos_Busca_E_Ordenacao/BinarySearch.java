import java.util.Scanner;

/** BinarySearch */
public class BinarySearch {
  public static void main(String[] args) {
    // Declaração de variáveis
    Scanner leitor = new Scanner(System.in);
    int[] vetor = new int[1000000000];
    int valor = 0;

    // Preenchimento sequencial do vetor
    for (int i = 0; i < vetor.length; i++) {
      vetor[i] = i;
    }

    // Realização de buscas
    while (valor != -1) {
      int contador = 0;
      System.out.println("Digite um valor a ser buscado: ");
      valor = leitor.nextInt();
      int inicio = 0;
      int fim = vetor.length - 1;
      while (inicio <= fim) {
        int meio = ((inicio + fim) / 2);
        contador++;
        if (vetor[meio] == valor) {
          System.out.println("ACHEI PORRA !!!!! Na posição " + meio + " Na tentativa " + contador);
          break;
        } else if (vetor[meio] > valor) {
          fim = meio - 1;
        } else {
          inicio = meio + 1;
        }
      }
    }
  }
}
