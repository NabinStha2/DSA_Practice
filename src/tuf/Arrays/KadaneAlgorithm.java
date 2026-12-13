package tuf.Arrays;

class KadaneAlgorithm {
    public static void main(String[] args) {
        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4}; int maxSum = maxSubArray(nums);
        System.out.println(maxSum);
    }

    public static int maxSubArray(int[] nums) {
        int max = Integer.MIN_VALUE; int sum = 0;

        for (int num : nums) {
            sum += num; if (sum > max) {
                max = sum;
            } if (sum < 0) {
                sum = 0;
            }
            // System.out.println(sum);
        } return max;
    }
}