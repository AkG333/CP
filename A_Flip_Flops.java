import java.util.*;
public class A_Flip_Flops{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            long c = sc.nextLong();
            long k = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            for(int i = 0 ; i < n ; i++){
                if(c >= arr[i]){
                    long diff = c - arr[i];
                    if(diff >= k){
                        c += k;
                        k = 0;
                    }else if(k > 0){
                        c += diff;
                        k = k-diff;
                    }
                    c += arr[i];
                }
                else break;
            }
            System.out.println(c);
        }
    }
}