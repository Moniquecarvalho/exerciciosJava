package collections;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ExercicioFila {

	public static void main(String[] args) {


        Scanner leia = new Scanner(System.in);
        Queue<String> fila = new LinkedList<>();

        int opcao;
        String nome;

        do {
            System.out.println("\n1 - Adicionar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Chamar Cliente");
            System.out.println("0 - Sair");
            System.out.print("Digite uma opção: ");
            opcao = leia.nextInt();
            leia.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o nome: ");
                    nome = leia.nextLine();
                    fila.add(nome);

                    System.out.println("\nFila:");
                    for (String cliente : fila) {
                        System.out.println(cliente);
                    }

                    System.out.println("Cliente Adicionado!");
                    break;

                case 2:
                    System.out.println("\nLista de Clientes na Fila:");
                    for (String cliente : fila) {
                        System.out.println(cliente);
                    }
                    break;

                case 3:
                    if (fila.isEmpty()) {
                        System.out.println("\nA Fila está vazia!");
                    } else {
                        fila.poll();

                        System.out.println("\nFila:");
                        for (String cliente : fila) {
                            System.out.println(cliente);
                        }

                        System.out.println("O Cliente foi Chamado!");
                    }
                    break;

                case 0:
                    System.out.println("\nPrograma Finalizado!");
                    break;

                default:
                    System.out.println("\nOpção inválida!");
            }

        } while (opcao != 0);

	}

}
