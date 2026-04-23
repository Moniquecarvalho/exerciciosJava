package lacoRepeticao;

import java.util.Scanner;

public class ExercicioDoWhilw2 {

	public static void main(String[] args) {
		
		double media;
		int numero, soma = 0, quantidade = 0;
		Scanner leia = new Scanner(System.in);
		
		do {
			
			System.out.println("\nDigite um número: ");
			numero = leia.nextInt();
			
			if (numero % 3 == 0 && numero != 0) {
				soma += numero;
				quantidade++;
			}

			
		} while (numero != 0);
		media = (double) soma / quantidade;
        System.out.println("\nA média de todos os números múltiplos de 3 é: " + media);

	}

}
