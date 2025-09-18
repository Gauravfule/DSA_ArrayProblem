import java.util.Scanner;

// Algo to find the largest element of array
public class Arraylargestno {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the size of array: ");
        int size = sc.nextInt();

        int arr[] = new int[size];

        // Input array elements
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Assume first element is largest
        int max = arr[0];

        // Compare with rest of the elements
        for (int i = 1; i < size; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        // Output
        System.out.println("The largest element of the array is: " + max);
    }
}
