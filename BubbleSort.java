public class BubbleSort {

    /**
     * Ordena o array usando Bubble Sort (O(n^2)).
     * A cada passagem, o maior elemento "borbulha" para o final.
     * @param arr array de inteiros a ser ordenado (modificado in-place)
     */
    public static void sort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    trocou = true;
                }
            }
            // Otimização: se nenhuma troca ocorreu, o array já está ordenado
            if (!trocou) break;
        }
    }
}
