package lista02;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio3 {

	public static void main(String[] args) {
		// Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);

        // Declara e instancia uma matriz 3x3.
        int[][] matriz = new int[3][3];
        
        // Variáveis para as somas das diagonais.
        int somaDiagonalPrincipal = 0;
        int somaDiagonalSecundaria = 0;

        System.out.println("Por favor, digite os elementos da Matriz 3x3:");

        // Laços de repetição FOR para preencher a matriz.
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                
                // Loop para garantir uma entrada válida para cada elemento.
                while (true) {
                    try {
                        System.out.printf("Elemento [%d][%d]: ", linha, coluna);
                        matriz[linha][coluna] = leia.nextInt();
                        break; // Sai do loop de validação se a entrada for válida.
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada inválida! Por favor, digite apenas números inteiros.");
                        leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
                    }
                }
            }
        }
        
        // Exibição dos elementos da matriz
        System.out.println("\nMatriz Digitada:");
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                System.out.print(matriz[linha][coluna] + "  ");
            }
            System.out.println();
        }

        // Exibição e cálculo da Diagonal Principal.
        System.out.println("\nElementos da Diagonal Principal:");
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][i] + " ");
            somaDiagonalPrincipal += matriz[i][i];
        }

        // Exibição e cálculo da Diagonal Secundária.
        System.out.println("\n\nElementos da Diagonal Secundária:");
        for (int i = 0; i < 3; i++) {
            System.out.print(matriz[i][2 - i] + " ");
            somaDiagonalSecundaria += matriz[i][2 - i];
        }

        // Exibição das somas.
        System.out.println("\n\nSoma dos Elementos da Diagonal Principal: " + somaDiagonalPrincipal);
        System.out.println("Soma dos Elementos da Diagonal Secundária: " + somaDiagonalSecundaria);
        
        // Fecha o objeto Scanner.
        leia.close();
    }
}