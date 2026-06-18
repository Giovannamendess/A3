public class MergeSort {

    /**
     * Ordena o array usando Merge Sort (O(n log n)).
     * Divide recursivamente o array ao meio e intercala as metades ordenadas.
     * @param arr array de inteiros a ser ordenado (modificado in-place)
     */
    public static void sort(int[] arr) {
        if (arr.length < 2) return;
        mergeSort(arr, 0, arr.length - 1);
    }

    private static void mergeSort(int[] arr, int esq, int dir) {
        if (esq >= dir) return;
        int meio = esq + (dir - esq) / 2;
        mergeSort(arr, esq, meio);
        mergeSort(arr, meio + 1, dir);
        intercalar(arr, esq, meio, dir);
    }

    /**
     * Intercala duas sub-listas já ordenadas em uma única lista ordenada.
     */
    private static void intercalar(int[] arr, int esq, int meio, int dir) {
        int tamanhoEsq = meio - esq + 1;
        int tamanhoDir = dir - meio;

        int[] tempEsq = new int[tamanhoEsq];
        int[] tempDir = new int[tamanhoDir];

        for (int i = 0; i < tamanhoEsq; i++) tempEsq[i] = arr[esq + i];
        for (int j = 0; j < tamanhoDir; j++) tempDir[j] = arr[meio + 1 + j];

        int i = 0, j = 0, k = esq;
        while (i < tamanhoEsq && j < tamanhoDir) {
            if (tempEsq[i] <= tempDir[j]) {
                arr[k++] = tempEsq[i++];
            } else {
                arr[k++] = tempDir[j++];
            }
        }
        while (i < tamanhoEsq) arr[k++] = tempEsq[i++];
        while (j < tamanhoDir) arr[k++] = tempDir[j++];
    }
}
