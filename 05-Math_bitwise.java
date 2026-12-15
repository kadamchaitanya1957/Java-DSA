// q1 find a number  is odd or even :

// as the last bit or also called as the least  significant bit (lsb) is 2 to the power zero in binary 
// therefore if that bit is 1 it is odd 
// or else the number  is one 

public  static boolean isOdd (int n ){
  return (n & 1) == 1    // if this returns true then the number is  odd as 
                         // any number anding with the ....000001 i.e 1 will return the true value of lsb 
  }
----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
  // leetcode 136 : Single number 
  // q2 in an array where each number appears twice and only one appears once 
  // find this number which appears only once
  // when a number is x - ored with 0 then we get the same number 
  // when a number is x - ored with the same number we get 0 
  
  public static int singlenumber (int unique , int[] arr ) {
    for(int i = 0; i<arr.length ; i++){
      unique = unique ^ arr[i];
    }
  if ( unique == 0 ) {
    return -1; //  that is all numbers habe a dduplicate 
  }
  return unique;
  --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
  // q3: Find the Unique Element (Negative Counterparts)
  // Given an array where every number has its negative counterpart (+x and -x) 
  // except for one number,find that unique number
  // Adding a number and its negative yields zero (x + (-x) = 0).
  // umming the entire array cancels out all matching pairs and leaves the unpaired number.

  public static int findUniqueWithNegatives(int[] arr) {
    int sum = 0;
    for (int n : arr) {
        sum += n;
    }
    return sum;
}
  --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
  
  // q4 to return the i th bit of a number :

  // to get the ith bit we need to and that bit with 1 in order to do that 
  // we use a mask number which stores the value which occurs when we left shift 1 i-1 number of times
  // for example if we need the 4th  bit we will left shift 1, 3 times hence  we get 
  // origanl number => (11001 [0] 101)
  // mask value =>   & (00000 [1] 000) 
  //----------------------------------
  // ith bit  ============>   [0]<- (the i th bit) 
  
  public static int iBit(int n , int i){
    int eiBit;
    int mask;
    mask = 1 << i-1;
    iBit = n & mask;
    return iBit
 }

  --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// q5 Set the ith bit : i.e if ith bit is 0 -> 1 and 1-> 1
// all the logic is the same of the last q just use or gate 
  
  public static int iBit(int n , int i){
    int mask;
    mask = 1 << i-1;
    n = n | mask;
    return n;
 }

  --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// q6 reset ith bit : if ith bit is 0 -> 0 and 1 -> 0
// convert the standard bitmask using ~(1 << (i - 1))
// so there is a 0 at position i and 1s everywhere else.
// its same logic as the previous questions just use an inverted mask value

public static int resetIthBit(int n, int i) {
    int mask = ~(1 << (i - 1));
    return n & mask;
}

  --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

/*
 * WHY 2'S COMPLEMENT = -N:
 *
 * 1. Fixed-Bit Overflow:
 *    In an n-bit system (e.g., 8 bits), values wrap around modulo 2^n because any
 *    extra carry bit beyond the nth bit is discarded:
 *        N + (-N) = 0  ==  2^n
 *
 * 2. Derivation:
 *        -N = 2^n - N
 *        -N = (2^n - 1) - N + 1
 *        -N = (11111111_2 - N) + 1   --> Subtracting N from all 1s flips every bit (~N)
 *        -N = ~N + 1                 --> 1's complement + 1
 *
 * 3. Quick Example (N = 10 in 8-bit):
 *       +10  =  00001010
 *       ~10  =  11110101  (1's complement)
 *     ~10+1  =  11110110  (-10 in 2's complement)
 *
 *    Check: 00001010 (+10) + 11110110 (-10) = 1 00000000 -> 9th bit discarded = 0.
 *
 * 4. Key Takeaways:
 *    - MSB (leftmost bit) = sign bit (0 = positive, 1 = negative).
 *    - Lets CPU subtract via addition: A - B = A + (~B + 1).
 *    - Only one zero (00000000) and range is [-2^(n-1) to 2^(n-1) - 1] (-128 to +127).
 */
  --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
    
    // Question7 : Find the 1-based position (from the right) of the first 1 bit in a number n.
    // Logic: In two's complement, -n flips all bits to the left of the rightmost 1 and keeps the rightmost 1 intact. 
    // Thus n & -n isolates that single 1 bit as a power of 2 ($2^{p-1}$). Taking $\log_2$ and adding 1 gives the exact position.
    
     public static int rightmostSetBitPos(int n) {
      if (n == 0) return 0;
      int isolated = n & -n;
    return (int) (Math.log(isolated) / Math.log(2)) + 1;
}

---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
//Q8 Given an array where every number appears $k$ times (e.g., 3 times) except one number that appears once, 
//find the unique number.Logic: If every duplicate appears $k$ times, the count of set bits at any bit position i across all numbers will be a multiple of k plus the bit contributed by the unique number. 
//Taking bitSum % k removes all duplicate contributions and reconstructs the unique number bit-by-bit.

  public static int findUniqueKTimes(int[] arr, int k) {
    int result = 0;
    for (int i = 0; i < 32; i++) {
        int bitSum = 0;
        for (int num : arr) {
            if ((num & (1 << i)) != 0) {
                bitSum++;
            }
        }
        if (bitSum % k != 0) {
            result |= (1 << i);
        }
    }
    return result;
}


--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------

// Q9: A magic number is defined as a power of 5 or a sum of unique powers of 5 ($5^1, 5^2, 5^1 + 5^2, 5^3, \dots$). 
// Find the $n$-th magic number. Logic: Writing n in binary maps directly to which powers of 5 are included 
// (e.g., $n = 6 = 110_2 -> 1 x 5^3 + 1 x 5^2 + 0 x 5^1 = 150). Extract each bit of n from right to left using n & 1, 
// multiply by the current power of 5, and right-shift n.

public static int nthMagicNumber(int n) {
    int ans = 0;
    int base = 5;
    while (n > 0) {
        int last = n & 1;
        n = n >> 1;
        ans += last * base;
        base *= 5;
    }
    return ans;
}
---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
  
// 10. Number of Digits in Base b
    // Question: Find how many digits are needed to write n in base b.
    // Logic: n has d digits in base b if b^(d - 1) <= n < b^d.
    //        Taking log_b gives d = floor(log(n) / log(b)) + 1.
    // =========================================================================
  
    public static int countDigitsInBase(int n, int base) {
        return (int) (Math.log(n) / Math.log(base)) + 1;
    }

// =========================================================================
    // 11. Sum of the n-th Row in Pascal's Triangle
    // Question: Find the sum of elements in the n-th row (1-indexed).
    // Logic: Row n elements are n-1C0 + n-1C1 + ... + n-1Cn-1 = 2^(n - 1).
    //        Left shifting 1 by (n - 1) computes 2^(n - 1) in O(1).
    // =========================================================================
    public static int pascalRowSum(int n) {
        return 1 << (n - 1);
    }

    // =========================================================================
    // 12. Check if a Number is a Power of 2
    // Question: Return true if positive integer n is a power of 2.
    // Logic: A power of 2 has a single '1' bit (1000), while (n - 1) has '0'
    //        there and all '1's after (0111). ANDing them yields 0.
    // =========================================================================
    public static boolean isPowerOfTwo(int n) {
        if (n <= 0) return false;
        return (n & (n - 1)) == 0;
    }

    // =========================================================================
    // 13. Calculate a^b (Binary Exponentiation)
    // Question: Compute base^power in O(log(power)) time.
    // Logic: Decompose exponent into binary (e.g., 3^6 = 3^4 * 3^2). Square
    //        currentBase each step and multiply into ans when bit is 1.
    // =========================================================================
    public static long power(int base, int power) {
        long ans = 1;
        long currentBase = base;
        while (power > 0) {
            if ((power & 1) == 1) {
                ans *= currentBase;
            }
            currentBase *= currentBase;
            power = power >> 1;
        }
        return ans;
    }

    // =========================================================================
    // 14. Count Total Set Bits (Brian Kernighan's Algorithm)
    // Question: Count the number of 1s in the binary representation of n.
    // Logic: n & (n - 1) clears the rightmost set bit in every step.
    //        Loop runs strictly once per set bit.
    // =========================================================================
    public static int countSetBits(int n) {
        int count = 0;
        while (n > 0) {
            count++;
            n = n & (n - 1);
        }
        return count;
    }

    // =========================================================================
    // 15. XOR of Numbers from 0 to a
    // Question: Find 0 ^ 1 ^ 2 ^ ... ^ a in O(1) time.
    // Logic: Cumulative XOR repeats in a cycle of 4 based on (a % 4).
    // =========================================================================
    public static int xorZeroToA(int a) {
        if (a % 4 == 0) return a;
        if (a % 4 == 1) return 1;
        if (a % 4 == 2) return a + 1;
        return 0;
    }

    // =========================================================================
    // 16. XOR of Numbers in Range [a, b]
    // Question: Find a ^ (a + 1) ^ ... ^ b in O(1) time.
    // Logic: xor(0..b) ^ xor(0..a-1) cancels out the prefix [0, a - 1]
    //        because x ^ x = 0.
    // =========================================================================
    public static int xorRange(int a, int b) {
        return xorZeroToA(b) ^ xorZeroToA(a - 1);
    }

    // =========================================================================
    // 17. Flipping an Image (Google / LeetCode #832)
    // Question: Reverse each row of a binary matrix and invert every bit.
    // Logic: Swap symmetric elements from outside in while XORing with 1
    //        (bit ^ 1 flips 0 <-> 1). Loop up to (len + 1) / 2 so the middle
    //        element in odd-length rows also gets inverted.
    // =========================================================================
    public static int[][] flipAndInvertImage(int[][] image) {
        for (int[] row : image) {
            for (int i = 0; i < (row.length + 1) / 2; i++) {
                int temp = row[i] ^ 1;
                row[i] = row[row.length - 1 - i] ^ 1;
                row[row.length - 1 - i] = temp;
            }
        }
        return image;
    }






  
