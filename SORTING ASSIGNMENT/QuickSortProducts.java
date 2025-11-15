public class QuickSortProducts {
    static void quickSort(double[] a, int low, int high) {
        if (low < high) {
            int p = partition(a, low, high);
            quickSort(a, low, p - 1);
            quickSort(a, p + 1, high);
        }
    }

    static int partition(double[] a, int low, int high) {
        double pivot = a[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;
                double t = a[i]; a[i] = a[j]; a[j] = t;
            }
        }
        double t = a[i + 1]; a[i + 1] = a[high]; a[high] = t;
        return i + 1;
    }

    public static void main(String[] args) {
        double[] prices = {29.99, 9.99, 49.99, 19.99, 5.0};
        quickSort(prices, 0, prices.length - 1);
        for (double p : prices) System.out.print(p + " ");
    }
}
