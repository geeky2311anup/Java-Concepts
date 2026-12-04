
import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader reader =
        new BufferedReader(new InputStreamReader(System.in));

    static StringTokenizer tokenizer;

    // Fast input
    static String next() throws IOException {
        while (tokenizer == null || !tokenizer.hasMoreTokens()) {
            String line = reader.readLine();
            if (line == null) return null;
            tokenizer = new StringTokenizer(line);
        }
        return tokenizer.nextToken();
    }

    static int nextInt() throws IOException {
        return Integer.parseInt(next());
    }

    static long nextLong() throws IOException {
        return Long.parseLong(next());
    }

    // Greatest Common Divisor
    static long gcd(long a, long b) {
        while (b != 0) {
            long rem = a % b;
            a = b;
            b = rem;
        }
        return Math.abs(a);
    }

    // Least Common Multiple
    static long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        return (a / gcd(a, b)) * b;
    }

    // Calculate GCD of adjacent elements
    static long[] buildGcdArray(long[] arr, int n) {
        long[] result = new long[n - 1];

        for (int i = 0; i < n - 1; i++) {
            result[i] = gcd(arr[i], arr[i + 1]);
        }

        return result;
    }

    // Count positions where the required value is smaller
    static int countOperations(long[] arr, long[] gcdArr, int n) {

        int count = 0;

        for (int i = 0; i < n; i++) {

            long required;

            if (i == 0) {
                required = gcdArr[0];
            } 
            else if (i == n - 1) {
                required = gcdArr[n - 2];
            } 
            else {
                required = lcm(gcdArr[i - 1], gcdArr[i]);
            }

            if (required < arr[i]) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) throws IOException {

        int testCases = nextInt();
        StringBuilder output = new StringBuilder();

        while (testCases-- > 0) {

            int n = nextInt();
            long[] arr = new long[n];

            for (int i = 0; i < n; i++) {
                arr[i] = nextLong();
            }

            // Read second array
            for (int i = 0; i < n; i++) {
                nextLong();
            }

            long[] gcdArr = buildGcdArray(arr, n);

            int answer = countOperations(arr, gcdArr, n);

            output.append(answer).append('\n');
        }

        System.out.print(output);
    }
}
    
