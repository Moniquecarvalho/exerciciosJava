package vetor;

import java.util.Scanner;

public class ExercicioVetor2 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int vetor[] = new int[10];
		int soma = 0;
		double media;

		for (int i = 0; i < 10; i++) {
			System.out.print("Digite o " + (i + 1) + "º número: ");
			vetor[i] = leia.nextInt();
		}

		System.out.println("\nElementos nos índices ímpares:");
		for (int i = 1; i < 10; i += 2) {
			System.out.print(vetor[i] + " ");
		}

		System.out.println("\n\nElementos pares:");
		for (int i = 0; i < 10; i++) {
			if (vetor[i] % 2 == 0) {
				System.out.print(vetor[i] + " ");
			}
		}

		for (int i = 0; i < 10; i++) {
			soma += vetor[i];
		}

		media = (double) soma / 10;

		System.out.println("\n\nSoma: " + soma);
		System.out.printf("Média: %.2f", media);

	}

}
