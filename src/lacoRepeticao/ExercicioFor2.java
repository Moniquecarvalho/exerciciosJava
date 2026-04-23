package lacoRepeticao;

import java.util.Scanner;

public class ExercicioFor2 {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		int numero, contadorPar = 0, contadorImpar = 0;

		for (int i = 1; i <= 10; i++) {

			System.out.println("Digite o " + i + "º número: ");
			numero = leia.nextInt();
			
			if (numero % 2 == 0) {
				contadorPar++;

			} else {
				contadorImpar++;
			}
			
		}
		System.out.println("\nTotal de números pares: " + contadorPar);
		System.out.println("\nTotal de números ímpares: " + contadorImpar);
		
	}
	
}
