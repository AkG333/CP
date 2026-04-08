import java.util.*;

public class B_Hourglass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long s = sc.nextLong();
            long k = sc.nextLong();
            long m = sc.nextLong();

            long flips = m / k;
            long d = m % k;

            long ans;
            if (flips % 2 == 0) {
                ans = Math.max(0, s - d);
            } else {
                long initial = Math.min(s, k);
                ans = Math.max(0, initial - d);
            }

            System.out.println(ans);
        }
    }
}
