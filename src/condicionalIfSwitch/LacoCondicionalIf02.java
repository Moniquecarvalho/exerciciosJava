package condicionalIfSwitch;

import java.util.Scanner;

public class LacoCondicionalIf02 {

	public static void main(String[] args) {
		
		Scanner leia = new Scanner(System.in);
		
		int numero;
		
		System.out.println("Digite um número: ");
		numero = leia.nextInt();
		
		if (numero % 2 == 0 && numero >= 0) {
			System.out.println("\nO Número " + numero + " é par e positivo!");
			
		} else if (numero % 2 == 0 && numero < 0) {
			System.out.println("\nO Número " + numero + " é par e negativo!");
			
		} else if (numero % 2 != 0 && numero >= 0) {
			System.out.println("\nO Número " + numero + " é ímpar e positivo!");
			
		} else {
            System.out.println("\nO Número " + numero + " é ímpar e negativo!");
        }
		
	}

}
