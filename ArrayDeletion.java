public class ArrayDeletion {
    public static void main(String[] args) {
        int k = 3; // index to delete (0-based)
        int a[] = {10, 20, 30, 40, 50};
        int n = a.length;

        // shift elements left from index k
        for (int i = k; i < n - 1; i++) {
            a[i] = a[i + 1];
        }

        // reduce logical size by 1
        n--;

        System.out.print("Array after deletion: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}