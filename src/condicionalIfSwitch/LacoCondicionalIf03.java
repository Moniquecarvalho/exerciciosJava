package condicionalIfSwitch;

import java.util.Scanner;

public class LacoCondicionalIf03 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		String nome;
		int idade;
		boolean primeiraDoacao;

		System.out.println("Digite o Nome e Sobrenome do doador : ");
		nome = leia.nextLine();

		System.out.println("Digite a Idade do doador: ");
		idade = leia.nextInt();

		System.out.println("Primeira doação de sangue? ");
		primeiraDoacao = leia.nextBoolean();

		if (idade >= 18 && idade <= 59) {
			System.out.println("\n" + nome + " está apto para doar sangue!");

		} else if (idade >= 60 && idade <= 69 && primeiraDoacao == false) {
			System.out.println("\n" + nome + " está apto para doar sangue!");

		} else {
			System.out.println("\n" + nome + " não está apto para doar sangue!");
		}

	}

}
