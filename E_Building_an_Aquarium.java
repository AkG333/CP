import java.util.*;
public class E_Building_an_Aquarium{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();

            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = sc.nextInt();

            Arrays.sort(a);

            long[] pref = new long[n + 1];
            for (int i = 0; i < n; i++) {
                pref[i + 1] = pref[i] + a[i];
            }

            long low = 1, high = (long) a[n - 1] + x;
            long ans = 1;

            while (low <= high) {
                long mid = (low + high) / 2;
                
                int k = lowerBound(a, mid);

                long water = mid * k - pref[k];

                if (water <= x) {
                    ans = mid;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            System.out.println(ans);
        }
    }

    static int lowerBound(int[] a, long key) {
        int l = 0, r = a.length;
        while (l < r) {
            int m = (l + r) / 2;
            if (a[m] < key) l = m + 1;
            else r = m;
        }
        return l;
    }
}