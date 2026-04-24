/*
 problem  = twosum
 Difficulty = easy
 Link: https://leetcode.com/problems/two-sum/
 Approach: Brute Force
 Time Complexity: O(n²) — two nested loops
 Space Complexity: O(1) — no extra space used
 */


package arrays;

class Solution {

    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i , j};
                }
            }
        }

        return new int[]{};

    }
}

// main class so made public
public class TwoSum {
    public static void main(String[] args) {

        Solution sol = new Solution();

        int[] nums = {2, 7, 11,15};
        int target = 9;
        int[] result = sol.twoSum(nums,target);

        System.out.println(result[0] + " , " + result[1]);

    }
}
