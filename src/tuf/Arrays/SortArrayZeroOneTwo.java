package tuf.Arrays;

class SortArrayZeroOneTwo {
    public static void main(String[] args) {
        int[] nums = {2, 0, 2, 1, 1, 0}; sortZeroOneTwo(nums);
        System.out.println(java.util.Arrays.toString(nums));
    }


    public static void sortZeroOneTwo(int[] nums) {
        int size = nums.length; int low = 0; int mid = 0; int high = size - 1;
        // int stepCount = 0;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid); low++; mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(nums, mid, high); high--;
            }
            // stepCount++;
            // System.out.println("step " + stepCount + " " + Arrays.toString(nums));
        }
    }

    public static void swap(int[] nums, int a, int b) {
        int temp = nums[a]; nums[a] = nums[b]; nums[b] = temp;
    }
}