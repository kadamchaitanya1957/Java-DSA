import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecursionSubsetSubsequenceString {

    public static void main(String[] args) {
        System.out.println("=== Q1: Skip a character ('a') ===");
        skipChar("", "baccdah");
        System.out.println("Returned: " + skipCharRet("baccdah"));

        System.out.println("\n=== Q2: Skip a string (\"apple\") ===");
        System.out.println(skipApple("bacapplecdah"));

        System.out.println("\n=== Q3: Skip \"app\" if it is not \"apple\" ===");
        System.out.println(skipAppNotApple("bacappcdah"));
        System.out.println(skipAppNotApple("bacapplecdah"));

        System.out.println("\n=== Q4: Print all subsequences of \"abc\" ===");
        subseq("", "abc");

        System.out.println("\n=== Q5: Return ArrayList of subsequences of \"abc\" ===");
        System.out.println(subseqRet("", "abc"));

        System.out.println("\n=== Q6: ASCII value of a character ===");
        char ch = 'a';
        System.out.println("'" + ch + "' -> " + (ch + 0));
        System.out.println("'" + ch + "' cast -> " + (int) ch);

        System.out.println("\n=== Q7: Subsequences with ASCII values of \"ab\" ===");
        subseqAscii("", "ab");
        System.out.println("Returned: " + subseqAsciiRet("", "ab"));

        System.out.println("\n=== Q8: Iterative subsets of {1, 2, 3} ===");
        int[] arr = {1, 2, 3};
        List<List<Integer>> subsets = subsetIterative(arr);
        for (List<Integer> list : subsets) {
            System.out.println(list);
        }

        System.out.println("\n=== Q9: Iterative subsets with duplicates {1, 2, 2} ===");
        int[] dupArr = {1, 2, 2};
        List<List<Integer>> uniqueSubsets = subsetDuplicate(dupArr);
        for (List<Integer> list : uniqueSubsets) {
            System.out.println(list);
        }
    }

    // -------------------------------------------------------------------------
    // Core Theory & Patterns
    // -------------------------------------------------------------------------
    // - Two ways to build recursive answers for strings:
    //     1. Pass the answer as an argument (processed `p`, unprocessed `up`).
    //     2. Create/return the answer inside the function body and combine results.
    // - Processed / Unprocessed (p / up) pattern:
    //     * Base case: when `up.isEmpty()`, `p` holds one complete answer.
    //     * Strings are immutable in Java, so `p + ch` and `up.substring(1)` create
    //       new objects per call and never mutate sibling recursion frames.
    // - Subset Pattern (Subsets for arrays, Subsequences for strings):
    //     * Apply whenever the problem involves taking some elements and ignoring others.
    //     * Relative order of elements is preserved; elements need not be contiguous.
    //     * For an input of length N, there are 2^N total subsets/subsequences.
    // - Iterative Subset Conversion:
    //     * Start with `[[]]`. For each element `num`, copy every existing list and
    //       append `num` to each copy.
    //     * Duplicates rule: sort the array first so duplicates are adjacent. When
    //       `arr[i] == arr[i - 1]`, only append `arr[i]` to the lists created in the
    //       immediately previous step (`start = prevEnd + 1`).
    // - ASCII conversion: in Java, `ch + 0` (or `(int) ch`) promotes `char` to `int`.
    // -------------------------------------------------------------------------

    // -------------------------------------------------------------------------
    // Q1: Skip a character (void - answer passed in argument)
    // Key Idea: Inspect `up.charAt(0)`; skip it if it equals 'a', otherwise append to `p`.
    // Recurrence: T(N) = T(N - 1) + O(N) due to substring/concatenation
    // Edge Cases: Empty string -> prints ""; all 'a's -> prints ""; no 'a's -> original string.
    // Time Complexity: O(N^2) because Java String substring & concat copy chars (O(N) work per step)
    // Space Complexity: O(N) recursion stack (O(N^2) total transient String allocations)
    // -------------------------------------------------------------------------
    static void skipChar(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        if (ch == 'a') {
            skipChar(p, up.substring(1));
        } else {
            skipChar(p + ch, up.substring(1));
        }
    }

    // -------------------------------------------------------------------------
    // Q1 (variant): Skip a character (returns String)
    // Key Idea: Keep only `up` as argument; prepend current char on return if it is not 'a'.
    // Recurrence: T(N) = T(N - 1) + O(N)
    // Edge Cases: Empty string -> returns "".
    // Time Complexity: O(N^2) due to String immutability
    // Space Complexity: O(N) call stack
    // -------------------------------------------------------------------------
    static String skipCharRet(String up) {
        if (up.isEmpty()) {
            return "";
        }
        char ch = up.charAt(0);
        if (ch == 'a') {
            return skipCharRet(up.substring(1));
        }
        return ch + skipCharRet(up.substring(1));
    }

    // -------------------------------------------------------------------------
    // Q2: Skip a string ("apple")
    // Key Idea: If `up` starts with "apple", jump ahead by 5 chars; else keep first char and advance by 1.
    // Recurrence: T(N) = T(N - 5) + O(N) or T(N - 1) + O(N)
    // Edge Cases: String shorter than 5 chars -> `startsWith("apple")` safely returns false.
    // Time Complexity: O(N^2) due to String substring & concatenation
    // Space Complexity: O(N) call stack
    // -------------------------------------------------------------------------
    static String skipApple(String up) {
        if (up.isEmpty()) {
            return "";
        }
        if (up.startsWith("apple")) {
            return skipApple(up.substring(5));
        }
        return up.charAt(0) + skipApple(up.substring(1));
    }

    // -------------------------------------------------------------------------
    // Q3: Skip "app" only when it is NOT "apple"
    // Key Idea: Check `up.startsWith("app") && !up.startsWith("apple")`; if true, skip 3 chars.
    // Recurrence: T(N) = T(N - 3) + O(N) or T(N - 1) + O(N)
    // Edge Cases: "apple" is preserved intact; standalone "app" or "appx" skips "app".
    // Time Complexity: O(N^2) due to String substring & concatenation
    // Space Complexity: O(N) call stack
    // -------------------------------------------------------------------------
    static String skipAppNotApple(String up) {
        if (up.isEmpty()) {
            return "";
        }
        if (up.startsWith("app") && !up.startsWith("apple")) {
            return skipAppNotApple(up.substring(3));
        }
        return up.charAt(0) + skipAppNotApple(up.substring(1));
    }

    // -------------------------------------------------------------------------
    // Q4: Print all subsequences of a string
    // Key Idea: For each character, make two recursive calls: include it or exclude it.
    // Recurrence: T(N) = 2 * T(N - 1) + O(N)
    // Edge Cases: Empty string -> prints ""; N chars -> 2^N lines (including empty subsequence).
    // Time Complexity: O(N * 2^N)
    // Space Complexity: O(N) call stack depth
    // -------------------------------------------------------------------------
    static void subseq(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subseq(p + ch, up.substring(1)); // take
        subseq(p, up.substring(1));      // ignore
    }

    // -------------------------------------------------------------------------
    // Q5: Return an ArrayList of all subsequences
    // Key Idea: Create local list at base case; merge `left` (take) and `right` (ignore) lists on return.
    // Recurrence: T(N) = 2 * T(N - 1) + O(2^N)
    // Edge Cases: Empty string -> returns `[""]`.
    // Time Complexity: O(N * 2^N)
    // Space Complexity: O(N * 2^N) to store all subsequences in the returned list
    // -------------------------------------------------------------------------
    static ArrayList<String> subseqRet(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> left = subseqRet(p + ch, up.substring(1));
        ArrayList<String> right = subseqRet(p, up.substring(1));
        left.addAll(right);
        return left;
    }

    // -------------------------------------------------------------------------
    // Q6 & Q7: Print all subsequences including ASCII value of each character
    // Key Idea: Three choices per character: take `ch`, ignore `ch`, or take `(ch + 0)` ASCII value.
    // Recurrence: T(N) = 3 * T(N - 1) + O(N)
    // Edge Cases: Empty string -> prints ""; N chars -> 3^N outputs.
    // Time Complexity: O(N * 3^N)
    // Space Complexity: O(N) call stack depth
    // -------------------------------------------------------------------------
    static void subseqAscii(String p, String up) {
        if (up.isEmpty()) {
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        subseqAscii(p + ch, up.substring(1));
        subseqAscii(p, up.substring(1));
        subseqAscii(p + (ch + 0), up.substring(1)); // char + 0 yields its ASCII int
    }

    // -------------------------------------------------------------------------
    // Q7 (variant): Return ArrayList of subsequences including ASCII values
    // Key Idea: Combine `first` (take char), `second` (ignore), and `third` (take ASCII value).
    // Recurrence: T(N) = 3 * T(N - 1) + O(3^N)
    // Edge Cases: Empty string -> returns `[""]`.
    // Time Complexity: O(N * 3^N)
    // Space Complexity: O(N * 3^N) to store all 3^N strings
    // -------------------------------------------------------------------------
    static ArrayList<String> subseqAsciiRet(String p, String up) {
        if (up.isEmpty()) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        ArrayList<String> first = subseqAsciiRet(p + ch, up.substring(1));
        ArrayList<String> second = subseqAsciiRet(p, up.substring(1));
        ArrayList<String> third = subseqAsciiRet(p + (ch + 0), up.substring(1));
        first.addAll(second);
        first.addAll(third);
        return first;
    }

    // -------------------------------------------------------------------------
    // Q8: Iterative subsets of an integer array (distinct elements)
    // Key Idea: Start with `[[]]`. For each `num`, clone all existing subsets and append `num`.
    // Edge Cases: Empty array -> returns `[[]]`.
    // Time Complexity: O(N * 2^N) (2^N subsets, copying up to N elements per subset)
    // Space Complexity: O(N * 2^N) for the output list of lists
    // -------------------------------------------------------------------------
    static List<List<Integer>> subsetIterative(int[] arr) {
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        for (int num : arr) {
            int n = outer.size(); // snapshot size before adding new lists
            for (int i = 0; i < n; i++) {
                List<Integer> internal = new ArrayList<>(outer.get(i));
                internal.add(num);
                outer.add(internal);
            }
        }
        return outer;
    }

    // -------------------------------------------------------------------------
    // Q9: Iterative subsets of an integer array with duplicate elements
    // Key Idea: Sort so duplicates are adjacent. If `arr[i] == arr[i - 1]`, only append
    //           `arr[i]` to subsets generated in the previous iteration (`start = end + 1`).
    // Edge Cases: All identical elements {2, 2, 2} -> [[], [2], [2, 2], [2, 2, 2]]; empty array -> [[]].
    // Time Complexity: O(N * 2^N) worst-case (all distinct) + O(N log N) for sorting
    // Space Complexity: O(N * 2^N) worst-case for the output list of lists
    // -------------------------------------------------------------------------
    static List<List<Integer>> subsetDuplicate(int[] arr) {
        Arrays.sort(arr);
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());

        int start = 0;
        int end = 0;
        for (int i = 0; i < arr.length; i++) {
            start = 0;
            // If current and previous elements are equal, only extend newly created subsets
            if (i > 0 && arr[i] == arr[i - 1]) {
                start = end + 1;
            }
            end = outer.size() - 1;
            int n = outer.size();
            for (int j = start; j < n; j++) {
                List<Integer> internal = new ArrayList<>(outer.get(j));
                internal.add(arr[i]);
                outer.add(internal);
            }
        }
        return outer;
    }
}
