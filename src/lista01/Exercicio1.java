package lista01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Vetor de 10 posições com números inteiros predefinidos.
        int[] vetor = { 2, 5, 1, 9, 4, 3, 7, 8, 10, 6 };
        
        int numeroBusca = 0;
        int posicao = -1; // Inicializa a posição com -1 para indicar que o número não foi encontrado.

        // Loop de validação de entrada para garantir que o usuário digite um número inteiro.
        while (true) {
            try {
                // Solicita o número que o usuário deseja encontrar.
                System.out.println("Digite o número que você deseja encontrar:");
                numeroBusca = leia.nextInt();
                break; // Sai do loop se a entrada for válida.
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite apenas um número inteiro.");
                leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
            }
        }
        
        // Laço de repetição FOR para percorrer todos os elementos do vetor.
        for (int i = 0; i < vetor.length; i++) {
            // Verifica se o número na posição atual do vetor é igual ao número de busca.
            if (vetor[i] == numeroBusca) {
                posicao = i; // Armazena a posição (índice) do número encontrado.
                break;       // Interrompe o loop assim que o número for encontrado para otimizar o código.
            }
        }
        
        // Verifica se o número foi encontrado.
        if (posicao != -1) {
            System.out.println("O número " + numeroBusca + " está localizado na posição: " + posicao);
        } else {
            System.out.println("O número " + numeroBusca + " não foi encontrado!");
        }
        
        // Fecha o objeto Scanner.
        leia.close();
    }
}