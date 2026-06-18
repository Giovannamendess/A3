import java.io.IOException;

/**
 * Trabalho Prático – EDAA 2026 | Trilha A3 – Parte II
 * Autores:
 *   Giovanna Marcelle Mendes Batista – RA 972310277
 *   Pedro Alvim Bastos da Silva      – RA 972311023
 *
 * Ponto de entrada do trabalho prático EDAA 2026.
 *
 * Fluxo:
 *   1. Gera os seis arquivos de teste (se ainda não existirem).
 *   2. Para cada arquivo, executa Bubble Sort e Merge Sort
 *      medindo apenas o tempo de ordenação (não o de leitura).
 *   3. Exibe tabela comparativa de tempos no console.
 *
 * Compilar:  javac -d out src/*.java
 * Executar:  java -cp out Main
 */
public class Main {

    // Configuração: defina como true SOMENTE se quiser aguardar 30~60 min pelo Bubble Sort no arquivo grande.
    // O relatório aceita o valor estimado (calculado a partir do tempo em n=1.000).
    private static final boolean EXECUTAR_BUBBLE_1M = false;

    public static void main(String[] args) throws IOException {

        System.out.println("=== Gerando arquivos de teste ===");
        FileGenerator.gerarArquivos();

        System.out.println("\n=== Executando ordenações ===\n");

        int[] tamanhos = {1_000, 1_000_000};
        String[] casos = {"melhor", "medio", "pior"};

        // Cabeçalho da tabela
        System.out.printf("%-30s %20s %20s%n", "Arquivo", "Bubble Sort (ms)", "Merge Sort (ms)");
        System.out.println("-".repeat(72));

        for (int n : tamanhos) {
            for (String caso : casos) {
                String nomeArquivo = "dados_" + caso + "_" + n + ".txt";

                // Lê o arquivo uma vez (fora do cronômetro)
                int[] original = FileGenerator.lerArquivo(nomeArquivo);

                String bubbleResultado;
                if (n == 1_000_000 && !EXECUTAR_BUBBLE_1M) {
                    bubbleResultado = "     (ignorado)";
                } else {
                    int[] arrBubble = copiar(original);
                    long inicioBubble = System.nanoTime();
                    BubbleSort.sort(arrBubble);
                    long fimBubble = System.nanoTime();
                    double tempoBubbleMs = (fimBubble - inicioBubble) / 1_000_000.0;
                    bubbleResultado = String.format("%20.3f", tempoBubbleMs);
                }

                int[] arrMerge = copiar(original);
                long inicioMerge = System.nanoTime();
                MergeSort.sort(arrMerge);
                long fimMerge = System.nanoTime();
                double tempoMergeMs = (fimMerge - inicioMerge) / 1_000_000.0;

                System.out.printf("%-30s %s %20.3f%n",
                        nomeArquivo, bubbleResultado, tempoMergeMs);
            }
        }

        System.out.println("\nConcluído.");
    }

    /** Cria uma cópia independente do array para não reutilizar array já ordenado. */
    private static int[] copiar(int[] original) {
        int[] copia = new int[original.length];
        System.arraycopy(original, 0, copia, 0, original.length);
        return copia;
    }
}
