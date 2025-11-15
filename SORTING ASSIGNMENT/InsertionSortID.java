public class InsertionSortID {
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] ids = {105, 42, 301, 150, 89};
        insertionSort(ids);
        for (int id : ids) System.out.print(id + " ");
    }
}
