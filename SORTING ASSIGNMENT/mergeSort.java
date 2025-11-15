public class mergeSort {
    static void mergeSort(double[] a, int l, int r) {
        if (l >= r) return;
        int m = (l + r) / 2;
        mergeSort(a, l, m);
        mergeSort(a, m + 1, r);
        merge(a, l, m, r);
    }

    static void merge(double[] a, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        double[] L = new double[n1];
        double[] R = new double[n2];
        for (int i = 0; i < n1; i++) L[i] = a[l + i];
        for (int j = 0; j < n2; j++) R[j] = a[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) a[k++] = L[i++];
            else a[k++] = R[j++];
        }
        while (i < n1) a[k++] = L[i++];
        while (j < n2) a[k++] = R[j++];
    }

    public static void main(String[] args) {
        double[] prices = {199.5, 49.0, 299.99, 150.0, 75.25};
        mergeSort(prices, 0, prices.length - 1);
        for (double p : prices) System.out.print(p + " ");
    }
}
