public class SelectionSortScores {
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < a.length; j++)
                if (a[j] < a[minIdx]) minIdx = j;
            int t = a[i]; a[i] = a[minIdx]; a[minIdx] = t;
        }
    }

    public static void main(String[] args) {
        int[] scores = {88, 72, 95, 60, 83};
        selectionSort(scores);
        for (int s : scores) System.out.print(s + " ");
    }
}
