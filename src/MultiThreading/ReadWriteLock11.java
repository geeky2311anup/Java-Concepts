
import java.util.*;

public class Main {

    // Check whether the given condition is satisfied
    private static boolean isPossible(long n, long m, long p, long q) {

        // If n is not divisible by p, the condition is satisfied
        if (n % p != 0) {
            return true;
        }

        // Calculate the number of complete groups
        long groups = n / p;

        // Verify whether the corresponding value matches m
        return groups * q == m;
    }

    // Process a single test case
    private static void solve(Scanner sc, StringBuilder output) {

        long a = sc.nextLong();
        long b = sc.nextLong();
        long c = sc.nextLong();
        long d = sc.nextLong();

        boolean valid = isPossible(a, b, c, d);

        output.append(valid ? "YES" : "NO").append('\n');
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int testCases = sc.nextInt();
        StringBuilder result = new StringBuilder();

        while (testCases-- > 0) {
            solve(sc, result);
        }

        System.out.print(result);
        sc.close();
    }
}
