import java.util.ArrayList;

public class Maths {

    public static void main(String[] args) {
        int n = 40;

        System.out.println("1. Prime check (1 to 20):");
        for (int i = 1; i <= 20; i++) {
            System.out.println(i + " is prime: " + isPrime(i));
        }

        System.out.println("\n2. Sieve of Eratosthenes (primes up to " + n + "):");
        boolean[] primes = new boolean[n + 1];
        sieve(n, primes);

        System.out.println("\n\n3. Binary Search Square Root of " + n + ":");
        System.out.printf("%.3f\n", binarySearchSqrt(n, 3));

        System.out.println("\n4. Newton-Raphson Square Root of " + n + ":");
        System.out.println(newtonSqrt(n));

        System.out.println("\n5. Factors of 20 (unsorted O(sqrt(n))):");
        factorsOptimized(20);

        System.out.println("\n6. Factors of 20 (sorted O(sqrt(n))):");
        factorsSorted(20);

        System.out.println("\n7. GCD & LCM:");
        System.out.println("GCD(4, 9) = " + gcd(4, 9));
        System.out.println("LCM(2, 7) = " + lcm(2, 7));
    }

    // -------------------------------------------------------------------------
    // Q1: Check if a single number is Prime
    // Key Idea: We only need to check divisors up to sqrt(n) because factors
    // repeat in pairs after sqrt(n) (e.g., 2 * 18 and 18 * 2).
    // Time Complexity: O(sqrt(n)) | Space Complexity: O(1)
    // -------------------------------------------------------------------------
    public static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        int c = 2;
        while (c * c <= n) {
            if (n % c == 0) {
                return false;
            }
            c++;
        }
        return true;
    }

    // -------------------------------------------------------------------------
    // Q2: Prime numbers till a given number n using the Sieve of Eratosthenes
    // Key Idea:
    // - boolean[] primes has size n + 1 (all values initially false).
    // - false means the index IS prime; true means it is NOT prime.
    // - For every prime i, mark all its multiples starting from i * i as true
    //   (smaller multiples like 2*i, 3*i were already marked by smaller primes).
    // Time Complexity: O(n * log(log(n))) | Space Complexity: O(n)
    // -------------------------------------------------------------------------
    public static void sieve(int n, boolean[] primes) {
        for (int i = 2; i * i <= n; i++) {
            if (!primes[i]) {
                for (int j = i * i; j <= n; j += i) {
                    primes[j] = true;
                }
            }
        }
        for (int i = 2; i <= n; i++) {
            if (!primes[i]) {
                System.out.print(i + " ");
            }
        }
    }

    // -------------------------------------------------------------------------
    // Q3: Square root of a number with precision p (Binary Search)
    // Key Idea:
    // - Use binary search to find the integer part of sqrt(n).
    // - IMPORTANT: After the loop, assign root = end (the floor of sqrt(n)).
    //   Otherwise root stays 0.0 and the decimal loop does unnecessary work.
    // - Incrementally refine p decimal places using incr (0.1, 0.01, ...).
    // Time Complexity: O(log(n) + p) | Space Complexity: O(1)
    // -------------------------------------------------------------------------
    public static double binarySearchSqrt(int n, int p) {
        int start = 0;
        int end = n;
        double root = 0.0;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mid * mid == n) {
                return mid;
            }
            if (mid * mid > n) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        // Assign the integer floor found by binary search
        root = end;

        double incr = 0.1;
        for (int i = 0; i < p; i++) {
            while (root * root <= n) {
                root += incr;
            }
            root -= incr;
            incr /= 10;
        }
        return root;
    }

    // -------------------------------------------------------------------------
    // Q4: Square root using the Newton-Raphson Method
    // Formula: root = 0.5 * (x + (n / x)), where x is the assumed guess.
    // Key Idea: Keep updating x until the error |root - x| is small enough.
    // Here we stop when error < 0.5 (or use 1e-6 for higher precision).
    // Time Complexity: O(log(n) * f(n)) where f(n) is cost of division
    // -------------------------------------------------------------------------
    public static double newtonSqrt(double n) {
        double x = n;
        double root;

        while (true) {
            root = 0.5 * (x + (n / x));

            if (Math.abs(root - x) < 0.5) {
                break;
            }
            x = root;
        }
        return root;
    }

    // -------------------------------------------------------------------------
    // Q5a: Factors of a number (Optimized - Unsorted)
    // Key Idea: Factors come in pairs (i, n / i). Only loop up to sqrt(n).
    // Edge case: If n / i == i (perfect square), print only once.
    // Time Complexity: O(sqrt(n)) | Space Complexity: O(1)
    // -------------------------------------------------------------------------
    public static void factorsOptimized(int n) {
        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                if (n / i == i) {
                    System.out.print(i + " ");
                } else {
                    System.out.print(i + " " + (n / i) + " ");
                }
            }
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Q5b: Factors of a number (Optimized - Sorted)
    // Key Idea: Print the smaller factor i immediately and store the larger
    // factor (n / i) in a list. Print the list in reverse at the end.
    // Time Complexity: O(sqrt(n)) | Space Complexity: O(sqrt(n))
    // -------------------------------------------------------------------------
    public static void factorsSorted(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i * i <= n; i++) {
            if (n % i == 0) {
                if (n / i == i) {
                    System.out.print(i + " ");
                } else {
                    System.out.print(i + " ");
                    list.add(n / i);
                }
            }
        }
        for (int i = list.size() - 1; i >= 0; i--) {
            System.out.print(list.get(i) + " ");
        }
        System.out.println();
    }

    // -------------------------------------------------------------------------
    // Q6: GCD / HCF using the Euclidean Algorithm
    // Formula: gcd(a, b) = gcd(b % a, a)
    // Base Case: When a == 0, the answer is b.
    // -------------------------------------------------------------------------
    public static int gcd(int a, int b) {
        if (a == 0) {
            return b;
        }
        return gcd(b % a, a);
    }

    // -------------------------------------------------------------------------
    // Q7: LCM using GCD
    // Relationship: a * b = GCD(a, b) * LCM(a, b)
    // Therefore:    LCM(a, b) = (a * b) / GCD(a, b)
    // -------------------------------------------------------------------------
    public static int lcm(int a, int b) {
        return (a * b) / gcd(a, b);
    }
}
