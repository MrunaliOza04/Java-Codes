package Iterative_Statements;

public class EvenAndOdd {
    public static void main(String[] args) {
        int[] nums = {3, 5, 2, 6};
        int k = 2;
        int n = nums.length;

        // ----- Step 1: First element -----
        int min = Integer.MAX_VALUE;
        int index = 0;

        // Allowed range for first pick: 0 to n - k
        for (int i = 0; i <= n - k; i++) {
            if (nums[i] < min) {
                min = nums[i];
                index = i; // remember where we picked it
            }
        }

        // ----- Step 2: Second element -----
        int secondElement = Integer.MAX_VALUE;

        // Allowed range for second pick: index+1 to end
        for (int j = index + 1; j < n; j++) {
            if (nums[j] < secondElement) {
                secondElement = nums[j];
            }
        }

        // ----- Output -----
        System.out.println(min + " " + secondElement);
    }
}
