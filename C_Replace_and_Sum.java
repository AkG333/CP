import java.util.Scanner;

public class C_Replace_and_Sum {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int q = sc.nextInt();
            int [] a = new int[n];
            int [] b = new int[n];
            for(int i = 0 ; i < n ; i++)a[i] = sc.nextInt();
            for(int i = 0 ; i < n ; i++)b[i] = sc.nextInt();

            a[n-1] = Math.max(a[n-1] , b[n-1]);
            for(int i = n-2 ; i>=0 ; i--){
                a[i] = Math.max(a[i] , Math.max(a[i+1] , b[i]));
            }

            int [] presum = new int[n];
            presum[0] = a[0];
            for(int i = 1 ; i < n ; i++){
                presum[i] = presum[i-1] + a[i];
            }

            int [] res = new int[q];
            int k = 0;
            for(int i = 0 ; i < q ; i++){
                int l = sc.nextInt()-1;
                int r = sc.nextInt()-1;
                if(l==0){
                    res[k++] = presum[r];
                }
                else{
                    res[k++] = presum[r] - presum[l-1];
                }
            }

            for(int i = 0 ; i < q ; i++){
                System.out.print(res[i] + " ");
            }
            System.out.println();
        }
    }
}
