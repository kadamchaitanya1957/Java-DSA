// Leetcode 268: Missing Number
// iven an array nums containing n distinct numbers in the range [0, n], 
// return the only number in the range that is missing from the array.

// Example 1:
// Input: nums = [3,0,1]
// Output: 2

// Explanation:
// n = 3 since there are 3 numbers, so all numbers are in the range [0,3].
// 2 is the missing number in the range since it does not appear in nums.


class Solution {
    public int missingNumber(int[] nums) {
        int i = 0;
        int temp;
        while(i < nums.length){
            int correct = nums[i];
        
            if(nums[i] < nums.length && nums[i] != nums[correct]){
                temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
            else{
                i++;
            }
        }

        for(int j=0 ; j < nums.length; j++){
            if(nums[j]!=j){
                return j;
            }
        }
      return nums.length;
    }
}
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
// Leetcode 448: Find all numbers disappeared in an array
// Given an array nums of n integers where nums[i] is in the range [1, n],
// return an array of all the integers in the range [1, n] that do not appear in nums.

// Example 1:

// Input: nums = [4,3,2,7,8,2,3,1]
// Output: [5,6]
// Example 2:

// Input: nums = [1,1]
// Output: [2]
 
class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer> missing = new ArrayList<>();
        int i = 0;
        int temp;
        while(i < nums.length){
            int correct = nums[i]-1;
            if(nums[i]!= nums[correct]){
                temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
            else{
                i++;
            }
        }
        for(int j = 0; j<nums.length; j++){
           if(nums[j]-1!=j){
            missing.add(j+1);
           }
        }
       return missing;
    }
}
--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
  
// Leetcode 287: Find the Duplicate number 
// Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
// There is only one repeated number in nums, return this repeated number.
// You must solve the problem without modifying the array nums and using only constant extra space.

// Example 1:
// Input: nums = [1,3,4,2,2]
// Output: 2
// Example 2:

// Input: nums = [3,1,3,4,2]
// Output: 3

class Solution {
    public int findDuplicate(int[] nums) {
      int i = 0;
      int temp;
      while( i < nums.length ){
         int correct = nums[i] -1;
         if(nums[i]!=nums[correct]){
            temp = nums[i];
            nums[i]= nums[correct];
            nums[correct]=temp;
         }
         else{
            i++;
         }
      }  
      return nums[nums.length-1];
    }
}
------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Leetcode 442: Find all duplicates in an array
// Given an integer array nums of length n where all the integers of nums are in the range [1, n] 
// and each integer appears at most twice, return an array of all the integers that appears twice.
// You must write an algorithm that runs in O(n) time and uses only constant auxiliary space, excluding the space needed to store the output

// Example 1:

// Input: nums = [4,3,2,7,8,2,3,1]
// Output: [2,3]

  
class Solution {
    public List<Integer> findDuplicates(int[ass ] nums) {
        ArrayList<Integer> duplicates = new ArrayList<>();
        int i = 0;
        int temp;
        while( i < nums.length ){
            int correct = nums[i] - 1;
            if(nums[i] != nums[correct]){
                temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
            else{
                i++;
            }
        }
        for(int j = 0; j<nums.length; j++){
            if(nums[j]-1 != j){
               duplicates.add(nums[j]); 
            }
        }
        return duplicates;
    }
}
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
// Leetcode 645: Set mismatch
// You have a set of integers s, which originally contains all the numbers from 1 to n.
// Unfortunately, due to some error, one of the numbers in s got duplicated to another number in the set, 
// which results in repetition of one number and loss of another number.

// You are given an integer array nums representing the data status of this set after the error.
// Find the number that occurs twice and the number that is missing and return them in the form of an array.

// Example 1:

// Input: nums = [1,2,2,4]
// Output: [2,3]
// Example 2:

// Input: nums = [1,1]
// Output: [1,2]
  
  class Solution {
    public int[] findErrorNums(int[] nums) {
        int[] duplicates = new int[2];
        int i = 0;
        int temp;
        while( i < nums.length ){
            int correct = nums[i] - 1;
            if(nums[i] != nums[correct]){
                temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            }
            else{
                i++;
            }
        }
        for(int j = 0; j<nums.length; j++){
            if(nums[j]-1 != j){
               duplicates[0] = (nums[j]); 
               duplicates[1] = (j+1);
            }
        }
        return duplicates;
    } 
    }
-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
// Leetcode 41: First Missing Positive
  
// Given an unsorted integer array nums. Return the smallest positive integer that is not present in nums.
// You must implement an algorithm that runs in O(n) time and uses O(1) auxiliary space.

// Example 1:
// Input: nums = [1,2,0]
// Output: 3
// Explanation: The numbers in the range [1,2] are all in the array.
// Example 2:

// Input: nums = [3,4,-1,1]
// Output: 2
// Explanation: 1 is in the array but 2 is missing.

class Solution {
    public int firstMissingPositive(int[] nums) {
      int i = 0;
      int temp;
      while(i<nums.length){
        int correct = nums[i] - 1;
        if(nums[i] > 0 && nums[i]<=nums.length && nums[i] != nums[correct]){
            temp = nums[i];
            nums[i] = nums[correct];
            nums[correct] = temp;
        }
        else{
         i++;
        }
      }
      for (int j = 0; j< nums.length; j++){
        if(nums[j]!= j+1){
            return j+1;
        }
      }
      return nums.length+1;
    }
}
------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
