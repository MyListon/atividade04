package lista01;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio2 {

	public static void main(String[] args) {
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);
        
        // Declaração do vetor para armazenar os 10 números inteiros.
        int[] vetor = new int[10];
        
        // Variáveis para a soma e contagem.
        int soma = 0;
        double media;

        System.out.println("Por favor, digite 10 números inteiros para preencher o vetor:");

        // Laço de repetição FOR para ler os 10 números e preencher o vetor.
        for (int i = 0; i < vetor.length; i++) {
            
            // Loop de validação de entrada com tratamento de exceção.
            while (true) {
                try {
                    System.out.print("Digite o " + (i + 1) + "º número: ");
                    vetor[i] = leia.nextInt();
                    soma += vetor[i]; // Adiciona o número lido à soma total.
                    break; // Sai do loop de validação se a entrada for válida.
                } catch (InputMismatchException e) {
                    System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                    leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
                }
            }
        }
        
        System.out.println("\n--- Análise do Vetor ---");

        // Exibe os elementos dos índices ímpares.
        System.out.print("Elementos nos índices ímpares: ");
        for (int i = 1; i < vetor.length; i += 2) { // O laço começa em 1 e pula de 2 em 2.
            System.out.print(vetor[i] + " ");
        }

        // Exibe os elementos que são números pares.
        System.out.print("\nElementos pares: ");
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] % 2 == 0) { // Verifica se o número é par.
                System.out.print(vetor[i] + " ");
            }
        }
        
        // Exibe a soma de todos os elementos.
        System.out.println("\nSoma: " + soma);
        
        // Calcula e exibe a média de todos os elementos.
        media = (double) soma / vetor.length; // Garante que a divisão resulte em um número real.
        System.out.printf("Média: %.2f\n", media); // Formata a saída para 2 casas decimais.
        
        // Fecha o objeto Scanner.
        leia.close();
    }
}