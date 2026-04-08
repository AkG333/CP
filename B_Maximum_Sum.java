import java.util.*;

public class B_Maximum_Sum {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();
            int k = sc.nextInt();

            long[] arr = new long[n];

            for (int i = 0; i < n; i++)
                arr[i] = sc.nextLong();

            Arrays.sort(arr);

            // prefix sum
            long[] prefix = new long[n + 1];
            for (int i = 0; i < n; i++)
                prefix[i + 1] = prefix[i] + arr[i];

            long maxSum = 0;

            // try removing x pairs of smallest
            for (int x = 0; x <= k; x++) {

                int left = 2 * x;
                int right = n - (k - x);

                if (left <= right) {
                    long sum = prefix[right] - prefix[left];
                    maxSum = Math.max(maxSum, sum);
                }
            }

            System.out.println(maxSum);
        }
    }
}
