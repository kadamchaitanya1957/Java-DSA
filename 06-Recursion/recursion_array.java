import java.util.ArrayList;
import java.util.Arrays;

public class RecursionArrayQuestions {

    public static void main(String[] args) {
        int[] sortedArr = {1, 2, 4, 8, 9, 12};
        int[] unsortedArr = {1, 2, 4, 3, 8};
        int[] searchArr = {3, 2, 1, 18, 9};
        int[] multiArr = {1, 2, 3, 4, 4, 8};
        int[] rotatedArr = {5, 6, 7, 8, 9, 1, 2, 3};

        System.out.println("=== Q1: Sorted Array ===");
        System.out.println(Arrays.toString(sortedArr) + " -> " + isSorted(sortedArr, 0));
        System.out.println(Arrays.toString(unsortedArr) + " -> " + isSorted(unsortedArr, 0));

        System.out.println("\n=== Q2: Linear Search ===");
        System.out.println("Find 18 (boolean): " + find(searchArr, 18, 0));
        System.out.println("Find 18 (index from start): " + findIndex(searchArr, 18, 0));
        System.out.println("Find 4 (index from last in multiArr): " + findIndexLast(multiArr, 4, multiArr.length - 1));
        System.out.println("Find 99 (not present): " + findIndex(searchArr, 99, 0));

        System.out.println("\n=== Q3: Linear Search (Multiple Occurrences - External List) ===");
        externalList.clear();
        findAllIndexExternal(multiArr, 4, 0);
        System.out.println("Indices of 4: " + externalList);

        System.out.println("\n=== Q4: Return ArrayList (Passed in Arguments) ===");
        ArrayList<Integer> passedList = findAllIndexArg(multiArr, 4, 0, new ArrayList<>());
        System.out.println("Indices of 4: " + passedList);

        System.out.println("\n=== Q5: Return ArrayList (No List Argument) ===");
        ArrayList<Integer> localList = findAllIndexNoArg(multiArr, 4, 0);
        System.out.println("Indices of 4: " + localList);

        System.out.println("\n=== Q6: Rotated Binary Search ===");
        System.out.println("Search 8 in " + Arrays.toString(rotatedArr) + " -> index "
                + rotatedBinarySearch(rotatedArr, 8, 0, rotatedArr.length - 1));
        System.out.println("Search 2 in " + Arrays.toString(rotatedArr) + " -> index "
                + rotatedBinarySearch(rotatedArr, 2, 0, rotatedArr.length - 1));
        System.out.println("Search 10 in " + Arrays.toString(rotatedArr) + " -> index "
                + rotatedBinarySearch(rotatedArr, 10, 0, rotatedArr.length - 1));
    }

    // -------------------------------------------------------------------------
    // CORE THEORY & NOTES: RECURSION WITH ARRAYS
    // -------------------------------------------------------------------------
    // - Pass-by-Value of References: In Java, the array object is NOT copied on
    //   each recursive call. Every stack frame holds a different reference
    //   variable pointing to the SAME array object in heap memory.
    // - Mutation Caution: Modifying an array (or list) inside one recursive call
    //   affects all other calls sharing that same object reference.
    // - Parameters vs. Body Variables:
    //   * Parameters are passed forward to future recursive calls.
    //   * Local variables declared in the method body exist only for that call.
    // - Returning Collections:
    //   * Passing a list as an argument reuses one shared object (efficient).
    //   * Creating a list inside the body creates a new object per call; merge
    //     results from below with list.addAll(ansFromBelowCalls) on the unwind.
    // -------------------------------------------------------------------------

    // -------------------------------------------------------------------------
    // Q1: Check if an Array is Sorted (Strictly Ascending)
    // Key Idea: Compare adjacent elements at index and index + 1; recurse on
    //           the remainder of the array.
    // Recurrence: f(i) = (arr[i] < arr[i + 1]) && f(i + 1)
    // Edge Cases: Empty or single-element array returns true (check length <= 1
    //             or start at index 0 with base case index == arr.length - 1).
    // Complexity: Time O(n) | Space O(n) call stack
    // -------------------------------------------------------------------------
    static boolean isSorted(int[] arr, int index) {
        if (arr.length <= 1 || index == arr.length - 1) {
            return true;
        }
        return arr[index] < arr[index + 1] && isSorted(arr, index + 1);
    }

    // -------------------------------------------------------------------------
    // Q2: Linear Search (Boolean, First Index, Last Index)
    // Key Idea: Check current element against target; otherwise recurse to
    //           index + 1 (or index - 1 when searching from the end).
    // Recurrence: f(i) = (arr[i] == target) || f(i + 1)
    // Edge Cases: Target not found (index reaches arr.length or -1); empty array.
    // Complexity: Time O(n) | Space O(n) call stack
    // -------------------------------------------------------------------------
    static boolean find(int[] arr, int target, int index) {
        if (index == arr.length) {
            return false;
        }
        return arr[index] == target || find(arr, target, index + 1);
    }

    static int findIndex(int[] arr, int target, int index) {
        if (index == arr.length) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return findIndex(arr, target, index + 1);
    }

    static int findIndexLast(int[] arr, int target, int index) {
        if (index == -1) {
            return -1;
        }
        if (arr[index] == target) {
            return index;
        }
        return findIndexLast(arr, target, index - 1);
    }

    // -------------------------------------------------------------------------
    // Q3: Linear Search - All Occurrences (Using External/Static List)
    // Key Idea: Append matching indices to a shared static ArrayList while
    //           recursing through the array.
    // Edge Cases: Target absent (list stays empty); remember to clear the
    //             static list between independent calls.
    // Complexity: Time O(n) | Space O(n) call stack + O(k) output list
    // -------------------------------------------------------------------------
    static ArrayList<Integer> externalList = new ArrayList<>();

    static void findAllIndexExternal(int[] arr, int target, int index) {
        if (index == arr.length) {
            return;
        }
        if (arr[index] == target) {
            externalList.add(index);
        }
        findAllIndexExternal(arr, target, index + 1);
    }

    // -------------------------------------------------------------------------
    // Q4: Return an ArrayList (Passed as an Argument)
    // Key Idea: Pass the same ArrayList reference through every recursive call;
    //           every call adds matches to the same heap object and returns it.
    // Edge Cases: Empty array or no matches returns the passed empty list.
    // Complexity: Time O(n) | Space O(n) call stack + O(k) output list
    // -------------------------------------------------------------------------
    static ArrayList<Integer> findAllIndexArg(int[] arr, int target, int index, ArrayList<Integer> list) {
        if (index == arr.length) {
            return list;
        }
        if (arr[index] == target) {
            list.add(index);
        }
        return findAllIndexArg(arr, target, index + 1, list);
    }

    // -------------------------------------------------------------------------
    // Q5: Return an ArrayList (Without Passing List in Arguments)
    // Key Idea: Create a new local list in each call for that call's match,
    //           recurse to collect answers from deeper calls, then merge with
    //           list.addAll(ansFromBelowCalls) while returning up the stack.
    // Note: Less optimal than Q4 due to creating an ArrayList per stack frame,
    //       but useful for patterns where state cannot be passed as an argument.
    // Edge Cases: Empty array or no matches returns an empty list.
    // Complexity: Time O(n) (or O(n^2) worst-case with repeated addAll copies)
    //             Space O(n) call stack + per-call list objects
    // -------------------------------------------------------------------------
    static ArrayList<Integer> findAllIndexNoArg(int[] arr, int target, int index) {
        ArrayList<Integer> list = new ArrayList<>();
        if (index == arr.length) {
            return list;
        }
        // Contains answer for this function call only
        if (arr[index] == target) {
            list.add(index);
        }
        ArrayList<Integer> ansFromBelowCalls = findAllIndexNoArg(arr, target, index + 1);
        list.addAll(ansFromBelowCalls);
        return list;
    }

    // -------------------------------------------------------------------------
    // Q6: Rotated Binary Search
    // Key Idea: At least one half of a rotated sorted array (left or right of
    //           mid) is always sorted. Check which half is sorted, then decide
    //           whether target lies in that sorted range to discard half.
    // Recurrence: T(n) = T(n / 2) + O(1)
    // Cases:
    //   1) arr[mid] == target -> return mid
    //   2) Left half sorted (arr[start] <= arr[mid]):
    //      - If target in [arr[start], arr[mid]], search left (mid - 1)
    //      - Else search right (mid + 1)
    //   3) Right half sorted (else):
    //      - If target in [arr[mid], arr[end]], search right (mid + 1)
    //      - Else search left (mid - 1)
    // Edge Cases: Target not found (start > end -> return -1); single element;
    //             unrotated sorted array (falls cleanly into Case 2).
    // Complexity: Time O(log n) | Space O(log n) call stack
    // -------------------------------------------------------------------------
    static int rotatedBinarySearch(int[] arr, int target, int start, int end) {
        if (start > end) {
            return -1;
        }

        int mid = start + (end - start) / 2;
        if (arr[mid] == target) {
            return mid;
        }

        if (arr[start] <= arr[mid]) {
            if (target >= arr[start] && target <= arr[mid]) {
                return rotatedBinarySearch(arr, target, start, mid - 1);
            } else {
                return rotatedBinarySearch(arr, target, mid + 1, end);
            }
        }

        if (target >= arr[mid] && target <= arr[end]) {
            return rotatedBinarySearch(arr, target, mid + 1, end);
        }
        return rotatedBinarySearch(arr, target, start, mid - 1);
    }
}
