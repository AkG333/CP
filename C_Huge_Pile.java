import java.util.*;

public class C_Huge_Pile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long n = sc.nextLong();
            long k = sc.nextLong();

            if (k > n) {
                System.out.println(-1);
                continue;
            }

            long cur = n;
            int time = 0;

            while (cur != k) {
                long a = cur / 2;       // floor
                long b = cur - a;       // ceil

                if (a >= k) {
                    cur = a;
                } else if (b >= k) {
                    cur = b;
                } else {
                    time = -1;
                    break;
                }

                time++;
            }

            System.out.println(time);
        }
    }
}
