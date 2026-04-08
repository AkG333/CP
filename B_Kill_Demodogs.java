import java.util.Scanner;

public class B_Kill_Demodogs {
	private static final int MOD = 1000000007;

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int t = scanner.nextInt(); // Read the number of test cases

		// Process each test case
		while (t-- > 0) {
            long n = scanner.nextLong();
			long ans = ((((n * (n + 1)) % MOD) * (4 * n - 1)) % MOD * 337) % MOD;
            System.out.println(ans);
		}
	}
}
