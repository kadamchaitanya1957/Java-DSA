public class Recursion {

    public static void main(String[] args) {
        System.out.println("1. Print numbers 1 to 5:");
        print(1);

        System.out.println("\n2. 4th Fibonacci number:");
        System.out.println(fibo(4));

        System.out.println("\n3. Binary Search (recursive):");
        int[] arr = {1, 2, 3, 4, 55, 66, 78};
        System.out.println(binarySearch(arr, 78, 0, arr.length - 1));
    }

    
    // -------------------------------------------------------------------------
    // Core Recursion Notes (Call Stack & Memory)
    // - Recursion: A function calling itself.
    // - Call Stack: While a function is executing, its frame stays on the stack.
    //   main() enters first and leaves last. Every call has separate memory.
    // - Base Condition: Stops recursion (prevents StackOverflowError).
    // - Tail Recursion: Recursive call is the last statement executed.
    // - 5-Step Approach:
    //   1) Break problem into smaller sub-problems
    //   2) Form recurrence relation
    //   3) Draw recursion tree (pen & paper + debugger)
    //   4) Trace left subtree before right subtree & stack push/pop flow
    //   5) Track return type and bubbled values
    // - Variables:
    //   Arguments -> values needed by future calls (e.g., s, e)
    //   Body      -> local to current call only (e.g., m)
    //   Return    -> always return sub-call results for non-void methods
    // - Recurrence Types:
    //   Linear (e.g., Fibonacci) vs Divide & Conquer (e.g., Binary Search)
    // -------------------------------------------------------------------------

    // -------------------------------------------------------------------------
    // Q1: Print numbers from 1 to 5
    // Key Idea: Replace print1..print5 with one recursive call passing n + 1.
    // Base Condition: When n == 5, print 5 and return.
    // Time Complexity: O(n) | Space Complexity: O(n) (call stack)
    // -------------------------------------------------------------------------
    public static void print(int n) {
        if (n == 5) {
            System.out.println(5);
            return;
        }
        System.out.println(n);
        print(n + 1); // tail recursion
    }

    // -------------------------------------------------------------------------
    // Q2: Nth Fibonacci Number
    // Recurrence Relation: fibo(n) = fibo(n - 1) + fibo(n - 2)
    // Key Idea:
    // - Left subtree (fibo(n - 1)) finishes completely before fibo(n - 2).
    // - Not tail recursion because addition happens after both calls return.
    // - Naive recursion repeats subproblems (e.g., fibo(2)); for n = 50 it
    //   hangs. Time is ~((1 + sqrt(5)) / 2)^n (golden ratio^n, not 2^n).
    //   Optimize later with DP / memoization.
    // Time Complexity: ~O(phi^n) | Space Complexity: O(n) (max stack depth)
    // -------------------------------------------------------------------------
    public static int fibo(int n) {
        if (n < 2) {
            return n;
        }
        return fibo(n - 1) + fibo(n - 2);
    }

    // -------------------------------------------------------------------------
    // Q3: Binary Search using Recursion
    // Recurrence Relation: T(n) = T(n / 2) + O(1) (Divide & Conquer)
    // Key Idea:
    // - s and e are arguments because future calls need the shrunk range.
    // - m is inside the body because it only matters for the current call.
    // - Always return the recursive sub-call so the found index reaches main().
    // Time Complexity: O(log(n)) | Space Complexity: O(log(n)) (call stack)
    // -------------------------------------------------------------------------
    public static int binarySearch(int[] arr, int target, int s, int e) {
        if (s > e) {
            return -1;
        }

        int m = s + (e - s) / 2;

        if (arr[m] == target) {
            return m;
        }
        if (target < arr[m]) {
            return binarySearch(arr, target, s, m - 1);
        }
        return binarySearch(arr, target, m + 1, e);
    }
}

// factorial of a number 
public static int factorial(int n){
     if (n<2){
     return 1;
     }
     return n * factorial(n-1);
 }

// reverse a number
// intialize int reverse = 0 in the main function first and pass it 
public static int reverseNum(int n , int reverse){
 if( n == 0){
    return reverse;
 }
    return reverseNum( n/10, reverse * 10 + ( n % 10 ));
}

// sum of digits of a number 
// intialize int sum = 0 in the main function first and then pass it
public static int sumOfDigits(int n, int sum){
    if( n == 0 ){
        return sum;
    }
    return sumOfDigits( n/10, sum + (n % 10));
}
    
    
    

