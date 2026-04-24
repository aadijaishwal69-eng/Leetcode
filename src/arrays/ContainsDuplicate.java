/*
Problem = Contains Duplicate
Difficulty = Easy
Link: https://leetcode.com/problems/contains-duplicate/
Approach: Brute Force
Time Complexity: O(n²) - two nested loops
Space Complexity: O(1) - no extra space
*/

package arrays;

class Duplicate{

    public Boolean containsDuplicate(int [] nums) {

        for(int i = 0 ; i<nums.length;i++) {
            for(int j = i+1; j<nums.length;j++) {
                if(nums[i] == nums[j]) {
                    return true;
                }
            }
        }

        return false;
    }


}

public class ContainsDuplicate {
    public static void main(String[] args) {

        Duplicate obj = new Duplicate();

        int[] nums = {1 ,2 , 3, 4};
        System.out.println(obj.containsDuplicate(nums));

    }
}
