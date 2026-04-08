import java.util.*;

public class B_Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            for (int i = 0; i < n; i++) {
                int greater = 0;
                int smaller = 0;
                
                for (int j = i + 1; j < n; j++) {
                    if (a[j] > a[i]) greater++;
                    else if (a[j] < a[i]) smaller++;
                }
                
                System.out.print(Math.max(greater, smaller) + " ");
            }
            
            System.out.println();
        }
    }
}