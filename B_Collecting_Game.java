import java.util.*;

public class B_Collecting_Game{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [][] arr = new int[n][2];
            for(int i = 0 ; i < n ; i++){
                arr[i][0] = i;
                arr[i][1] = sc.nextInt();
            }
            Arrays.sort(arr , (a,b) -> Integer.compare(a[1] , b[1]));
            if(arr[n-1][1]==arr[0][1]){
                for(int i = 0 ; i < n ; i++){
                    System.out.println((n-1)+" ");
                }
                continue;
            }
            long [] preSum = new long[n];
            preSum[0] = arr[0][1];
            for(int i = 1 ; i < n ; i++){
                preSum[i] = preSum[i-1] + arr[i][1];
            }
            int res[] = new int[n];
            res[n-1] = n-1;
            for(int i = n-2 ; i >= 0 ; i--){
                if(preSum[i] >= arr[i+1][1]){
                    res[i] = res[i+1];
                }
                else{
                    res[i] = i;
                }
            }
            int ans[] = new int[n];
            for(int i = 0 ; i < n ; i++){
                int idx = arr[i][0];
                ans[idx] = res[i];
            }
            for(int i = 0 ; i < n ; i++){
                System.out.print(ans[i]+" ");
            }
            System.out.println();
        }
    }
}