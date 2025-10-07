package Arrays_Problems;

public class ShuffleArrays {


        public static void main(String[] args) {
            int[] nums = {1, 2, 3, 1, 1, 3};
            int n = nums.length;
            int result = 0;

            // goes through loop
            for (int i = 0; i < nums.length; i++) {
                // goes for other values
                for (int j = i+1; j <n ; j++) {

                    // compares numeric values in the array
                    if (nums[i] == nums[j]) {
                        // counts for ggod pairs
                        result++;

                      //  System.out.println(i +"," + j);
                       System.out.println(result);
                    }
                  // System.out.println(result);

                }

            }

        }
        }


