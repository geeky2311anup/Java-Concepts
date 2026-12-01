
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        long result = 0;

        for (int i = 0; i < n; i++) {
            long rowMin = Long.MAX_VALUE;

            for (int j = 0; j < m; j++) {
                long value = sc.nextLong();
                rowMin = Math.min(rowMin, value);
            }

            result = Math.max(result, rowMin);
        }

        System.out.println(result);
        sc.close();
    }
}
