// Algo array intersion in k th postion

public class ArrayInsertion {
    public static void main(String[] args) {
        int k = 2;       // index where we want to insert
        int item = 30;   // item to insert
        int a[] = {10, 20, 40, 50};

        // create new array with +1 size
        int b[] = new int[a.length + 1];

        // copy elements before k
        for (int i = 0; i < k; i++) {
            b[i] = a[i];
        }

        // insert item
        b[k] = item;

        // copy remaining elements
        for (int i = k; i < a.length; i++) {
            b[i + 1] = a[i];
        }

        // print result
        System.out.print("Array after insertion: ");
        for (int i : b) {
            System.out.print(i + " ");
        }
    }
}
