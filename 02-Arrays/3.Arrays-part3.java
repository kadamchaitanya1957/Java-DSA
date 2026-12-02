//Leetcode : 1929 Concatenation of array 
//Given an integer array nums of length n, you want to create an array ans of length 2n where ans[i] == nums[i] and ans[i + n] == nums[i] for 0 <= i < n (0-indexed).
//Specifically, ans is the concatenation of two nums arrays.
//Return the array ans.
  
//Example 1:
// Input: nums = [1,2,1]
// Output: [1,2,1,1,2,1]
// Explanation: The array ans is formed as follows:
// - ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
// - ans = [1,2,1,1,2,1]

class Solution {
    public int[] getConcatenation(int[] nums) {
       int[] ans = new int[2 * nums.length];
        for(int i =0 ; i < nums.length; i++){
            ans[i] = nums[i];
            ans[nums.length + i] = nums[i];
        }
        return ans;
}
}

// Leetcode 1480 : Running sum of 1d array 
// Given an array nums. We define a running sum of an array as runningSum[i] = sum(nums[0]…nums[i]).
// Return the running sum of nums.

// Example 1:
// Input: nums = [1,2,3,4]
// Output: [1,3,6,10]
// Explanation: Running sum is obtained as follows: [1, 1+2, 1+2+3, 1+2+3+4].

class Solution {
    public int[] runningSum(int[] nums) {
        int sum = 0;
        for(int i = 0 ; i< nums.length ; i++){
            sum = sum + nums[i];
            nums[i] = sum;     
        }
        return nums;
    }
}


