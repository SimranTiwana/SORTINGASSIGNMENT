public class CountingSortAges {
    static int[] countingSortAges(int[] a) {
        int min = 10, max = 18;
        int range = max - min + 1;
        int[] count = new int[range];
        for (int v : a) count[v - min]++;
        for (int i = 1; i < range; i++) count[i] += count[i - 1];
        int[] out = new int[a.length];
        for (int i = a.length - 1; i >= 0; i--) {
            int v = a[i];
            out[count[v - min] - 1] = v;
            count[v - min]--;
        }
        return out;
    }

    public static void main(String[] args) {
        int[] ages = {12, 10, 14, 12, 18, 11};
        int[] sorted = countingSortAges(ages);
        for (int age : sorted) System.out.print(age + " ");
    }
}
