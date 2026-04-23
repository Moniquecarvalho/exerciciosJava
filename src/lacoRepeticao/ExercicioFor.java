package lacoRepeticao;

import java.util.Scanner;

public class ExercicioFor {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		int primeiroNumero, ultimoNumero, contador;

		System.out.println("\nDigite o primeiro número do intervalo: ");
		primeiroNumero = leia.nextInt();

		System.out.println("\nDigite o último número do intervalo: ");
		ultimoNumero = leia.nextInt();

		
		if (primeiroNumero >= ultimoNumero) {

			System.out.println("Intervalo inválido!");
			
		} else {

			System.out.println("No Intervalo entre " + primeiroNumero + " e " + ultimoNumero + ":");

			for (contador = primeiroNumero; contador <= ultimoNumero; contador++) {

				if (contador % 3 == 0 && contador % 5 == 0) {

					System.out.println(contador + " é múltiplo de 3 e 5");
				}

			}
		}
	}
}
