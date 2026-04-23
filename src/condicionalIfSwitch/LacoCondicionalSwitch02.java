package condicionalIfSwitch;

import java.util.Scanner;

public class LacoCondicionalSwitch02 {

	public static void main(String[] args) {

		Scanner leia = new Scanner(System.in);

		String nome, cargo = "";
		int codigo;
		float salario, reajuste = 0, novoSalario;

		System.out.print("Nome do colaborador: ");
		nome = leia.nextLine();

		System.out.print("Cargo: ");
		codigo = leia.nextInt();

		System.out.print("Salário: R$ ");
		salario = leia.nextFloat();

		switch (codigo) {

		case 1:
			cargo = "Gerente";
			reajuste = 0.10f;
			break;

		case 2:
			cargo = "Vendedor";
			reajuste = 0.07f;
			break;

		case 3:
			cargo = "Supervisor";
			reajuste = 0.09f;
			break;

		case 4:
			cargo = "Motorista";
			reajuste = 0.06f;
			break;

		case 5:
			cargo = "Estoquista";
			reajuste = 0.05f;
			break;

		case 6:
			cargo = "Técnico de TI";
			reajuste = 0.08f;
			break;

		default:
			System.out.println("Código inválido!");
			leia.close();
			return;
		}

		novoSalario = salario + (reajuste * salario);

		System.out.println("\nNome do colaborador: " + nome);
		System.out.println("Cargo: " + cargo);
		System.out.printf("Salário: R$ %.2f%n", novoSalario);

	}

}
