import java.io.*;
import java.util.Random;

/**
 * Gera os arquivos de entrada para os casos de teste:
 *   - melhor caso:  array já ordenado (crescente)
 *   - caso médio:   array com valores aleatórios
 *   - pior caso:    array em ordem decrescente (pior caso para Bubble Sort)
 *
 * Tamanhos: 1.000 e 1.000.000 elementos.
 */
public class FileGenerator {

    public static void gerarArquivos() throws IOException {
        int[] tamanhos = {1_000, 1_000_000};
        String[] casos   = {"melhor", "medio", "pior"};

        for (int n : tamanhos) {
            for (String caso : casos) {
                String nomeArquivo = "dados_" + caso + "_" + n + ".txt";
                int[] dados = gerarArray(n, caso);
                salvar(nomeArquivo, dados);
                System.out.println("Arquivo gerado: " + nomeArquivo);
            }
        }
    }

    private static int[] gerarArray(int n, String caso) {
        int[] arr = new int[n];
        switch (caso) {
            case "melhor":
                for (int i = 0; i < n; i++) arr[i] = i + 1;
                break;
            case "pior":
                for (int i = 0; i < n; i++) arr[i] = n - i;
                break;
            case "medio":
            default:
                Random rng = new Random(42); // semente fixa para reprodutibilidade
                for (int i = 0; i < n; i++) arr[i] = rng.nextInt(n * 10);
                break;
        }
        return arr;
    }

    private static void salvar(String nomeArquivo, int[] dados) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (int v : dados) {
                bw.write(Integer.toString(v));
                bw.newLine();
            }
        }
    }

    /** Lê um arquivo de inteiros (um por linha) e retorna o array. */
    public static int[] lerArquivo(String nomeArquivo) throws IOException {
        // Primeira passagem: contar linhas
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            while (br.readLine() != null) count++;
        }
        int[] arr = new int[count];
        int idx = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                arr[idx++] = Integer.parseInt(linha.trim());
            }
        }
        return arr;
    }
}
