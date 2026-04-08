import java.util.*;

public class C_Game_with_a_Fraction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            long p = sc.nextLong();
            long q = sc.nextLong();

            // compare 3p and 2q safely
            if (p >= (2*q + 2) / 3) {
                System.out.println("Bob");
            } else {
                System.out.println("Alice");
            }
        }
    }
}
