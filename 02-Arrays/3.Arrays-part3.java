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
-------------------------------------------------------------------------------------------------------------------------
     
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
-------------------------------------------------------------------------------------------------------------------------
     
     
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
-------------------------------------------------------------------------------------------------------------------------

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

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Leetcode 35: Search insert position
// Given a sorted array of distinct integers and a target value, return the index if the target is found. 
// If not, return the index where it would be if it were inserted in order.
// You must write an algorithm with O(log n) runtime complexity.

// Example 1:
// Input: nums = [1,3,5,6], target = 5
// Output: 2
  
// Example 2:
// Input: nums = [1,3,5,6], target = 2
// Output: 1

  class Solution {
    public int searchInsert(int[] nums, int target) {
        int beg = 0;
        int end = nums.length-1;
        int mid = (beg + (end -beg)/2);
        while(beg <= end){
            mid = (beg + (end -beg)/2);
            if(target == nums[mid]){
                return mid;
            }
                else{
                if(target < nums[mid]){
                    end = mid - 1;
                }
                else{
                    beg = mid + 1;
                }

            }
         }
        return beg;
    }
}
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Leetcode 
// Given a non-negative integer x, return the square root of x rounded down to the nearest integer. 
// The returned integer should be non-negative as well.
// You must not use any built-in exponent function or operator.

// For example, do not use pow(x, 0.5) in c++ or x ** 0.5 in python.

// Example 1:
// Input: x = 4
// Output: 2
// Explanation: The square root of 4 is 2, so we return 2.
// Example 2:

// Input: x = 8
// Output: 2
// Explanation: The square root of 8 is 2.82842..., and since we round it down to the nearest integer, 2 is returned.
 
lass Solution {
    public int mySqrt(int x) {
        int low = 1;
        int high = x/2;
        int mid = -1;
        if (x<2){
            return x;
        }
        while(low <= high)
        { mid = (low + (high - low)/2);
          if( mid == x/mid){
            return mid;
          }
          else if (mid > x/mid){
            high = mid - 1;
          }
          else if (mid < x/mid){
            low = mid + 1;
          } 
        }

      return high;
    }
}


