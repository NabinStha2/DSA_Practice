package tuf.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ThreeSum {
    public static void main(String[] args) {
        int[] nums = {-1, 0, 1, 2, -1, -4}; List<List<Integer>> result = threeSum(nums);
        System.out.println(result);
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();

        Arrays.sort(nums); // n log(n)
        for (int i = 0; i < nums.length - 2; i++) { // O(n^2)
            if (i > 0 && nums[i - 1] == nums[i]) {
                continue;
            }

            int j = i + 1; int k = nums.length - 1;

            while (j < k) {
                int sum = nums[i] + nums[j] + nums[k]; if (sum < 0) {
                    j++;
                } else if (sum > 0) {
                    k--;
                } else {
                    List<Integer> temp = List.of(nums[i], nums[j], nums[k]); res.add(temp); j++;
                    k--; while (j < k && nums[j] == nums[j - 1]) j++;
                    while (j < k && nums[k] == nums[k + 1]) k--;
                }
            }
        } return res;
    }
}