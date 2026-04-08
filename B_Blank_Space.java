import java.util.*;
public class B_Blank_Space{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            int res = 0;
            for(int i = 0 ; i < n ; i++){
                if(arr[i]==1)continue;
                int count = 0;
                while(i<n && arr[i]==0){
                    count++;
                    i++;
                }
                res = Math.max(res , count);
            }
            System.out.println(res);
        }
    }
}