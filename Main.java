import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        int T = A.nextInt();

        while (T-- > 0) {
            int n = A.nextInt();
            char[] arr = new char[n];
            
            for (int i = 0; i < n; i++) {
                arr[i] = A.next().charAt(0);
            }

            int res = 0, cnt = 0;

            for (int i = 0; i < n; i++) {
                if (arr[i] == '#') {
                    if (cnt != 0) {
                        res += (cnt / 2 + 1);
                        cnt = 0;
                    }
                } else {
                    cnt++;
                }
            }

            // Handle leftover characters after last '#'
            if (cnt != 0) {
                res += (cnt / 2 + 1);
            }

            System.out.println(res);
        }
    }
}
