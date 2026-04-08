import java.util.*;

public class B_Erase_First_or_Second_Letter{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();

        while (T-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            HashSet<Character> set = new HashSet<>();
            int count = 0;
            long res = 0;   

            for (int i = 0; i < n; i++) {
                if (!set.contains(s.charAt(i))) {
                    set.add(s.charAt(i));
                    count++;
                }
                res += count;
            }

            System.out.println(res);
        }
    }
}


