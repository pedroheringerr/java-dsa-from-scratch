import java.util.Scanner;

/** Bubblesort */
public class BubbleSort {
  public static void main(String[] args) {
    Scanner leitor = new Scanner(System.in);
    int[] vetor = new int[5];

    // Entrada de dados
    for (int i = 0; i < vetor.length; i++) {
      System.out.println("Digite o valor da posição " + i + ": ");
      vetor[i] = leitor.nextInt();
    }

    leitor.close();

    // Processamento
    boolean troquei = true;
    while (troquei) {
      troquei = false;
      for (int i = 0; i < (vetor.length - 1); i++) {
        if (vetor[i] > vetor[i + 1]) {
          int temp = vetor[i];
          vetor[i] = vetor[i + 1];
          vetor[i + 1] = temp;
          troquei = true;
        }
      }
    }

    // Saída de dados
    for (int i = 0; i < vetor.length; i++) {
      System.out.println("vetor[" + i + "]: " + vetor[i]);
    }
  }
}
