public class MajorityElement{
    public static void main(String[] args) {
        int[] arr = {2, 2, 1, 1, 2, 2, 3};
        int n = arr.length;
        int majorityElement = -1;

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if (count > n / 2) {
                majorityElement = arr[i];
                break;
            }
        }

        if (majorityElement != -1) {
            System.out.println("Majority Element: " + majorityElement);
        } else {
            System.out.println("No Majority Element found");
        }
    }
}