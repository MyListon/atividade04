package lista02;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class Exercicio4 {

	public static void main(String[] args) {
		// Define a localidade para o formato de números brasileiros (vírgula como separador decimal).
        Locale.setDefault(new Locale("pt", "BR"));

        // Cria um objeto Scanner para ler a entrada do usuário.
        Scanner leia = new Scanner(System.in);
        
        // Declaração e instanciação da matriz para as notas (10 participantes x 4 bimestres).
        double[][] notas = new double[10][4];
        
        // Declaração do vetor para armazenar as médias dos participantes.
        double[] medias = new double[10];

        System.out.println("Por favor, digite as notas dos 10 participantes:");

        // Laços de repetição FOR para preencher a matriz com as notas.
        for (int i = 0; i < 10; i++) { // Laço para os participantes (linhas).
            double somaNotasParticipante = 0;
            System.out.println("\nNotas do Participante " + (i + 1) + ":");
            
            for (int j = 0; j < 4; j++) { // Laço para os bimestres (colunas).
                
                // Loop de validação de entrada para garantir notas válidas.
                while (true) {
                    try {
                        System.out.printf("Digite a nota do %dº Bimestre: ", (j + 1));
                        notas[i][j] = leia.nextDouble();
                        
                        // Verifica se a nota está no intervalo de 0 a 10.
                        if (notas[i][j] >= 0 && notas[i][j] <= 10) {
                            somaNotasParticipante += notas[i][j]; // Adiciona a nota à soma do participante.
                            break; // Sai do loop de validação se a nota for válida.
                        } else {
                            System.out.println("Nota inválida! Por favor, digite um valor entre 0 e 10.");
                        }
                    } catch (InputMismatchException e) {
                        System.out.println("Entrada inválida! Por favor, digite apenas números.");
                        leia.nextLine(); // Limpa o buffer do scanner para evitar um loop infinito.
                    }
                }
            }
            
            // Calcula a média do participante e armazena no vetor de médias.
            medias[i] = somaNotasParticipante / 4;
        }

        System.out.println("\n--- Médias dos Participantes ---");
        
        // Laço de repetição FOR para exibir a média de cada participante.
        for (int i = 0; i < medias.length; i++) {
            // Usa Locale.getDefault() para obter o padrão do sistema ou o que foi definido.
            System.out.printf("Média do Participante %d: %.1f\n", (i + 1), medias[i]);
        }
        
        // Fecha o objeto Scanner.
        leia.close();
    }
}