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

// Leetcode 136: Single number
// Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
// You must implement a solution with a linear runtime complexity and use only constant extra space.
  
// Example 1:
// Input: nums = [2,2,1]
// Output: 1
class Solution {
    public int singleNumber(int[] nums)
     { int result = 0;
     for(int num: nums){                       //x-or operation says 'a' xor 0 is a and 'a' xor 'a' is 0 
        result = result ^ num;                 //  so if there is a number which does not have a duplicate then it will bee returned as the result 
                                               // if it returns 0 it means there is no single number
     }
     return result;
}
}

// Leetcode 217: Contains Duplicate
// Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.

// Example 1:
// Input:
// int[] nums = new int[]{1, 2, 3, 1};
// Output: true
// Explanation:
// The element 1 occurs at the indices 0 and 3.

class Solution {
    public boolean containsDuplicate(int[] nums) {
      Set<Integer> seen = new HashSet<>();
for(int num : nums){
       if (seen.contains(num))
       {return true;
       }
       seen.add(num);
      }
      return false;
}
}



