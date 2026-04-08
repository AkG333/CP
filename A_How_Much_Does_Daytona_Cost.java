import java.util.Scanner;
public class A_How_Much_Does_Daytona_Cost{
    public static void main(String [] args){
    Scanner sc = new Scanner(System.in);
    int T = sc.nextInt();
    while (T-- > 0) {
        int n = sc.nextInt();
        int k = sc.nextInt(); // fix is here
        boolean flag = false;
        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();
            if (num == k) {
                flag = true;
            }
        }
        System.out.println(flag ? "YES" : "NO");
    }
}
}
