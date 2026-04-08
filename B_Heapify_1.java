import java.util.*;

public class B_Heapify_1 {

    static int oddPart(int x) {
        while (x % 2 == 0) {
            x /= 2;
        }
        return x;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            boolean possible = true;

            for (int i = 1; i <= n; i++) {

                int x = sc.nextInt();

                if (oddPart(i) != oddPart(x)) {
                    possible = false;
                }
            }

            System.out.println(possible ? "YES" : "NO");
        }
    }
}
