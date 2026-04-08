import java.util.Scanner;
public class B_Lunatic_Never_Content{
    public static int gcd(int a , int b){
        if(a==0)return b;
        if(b==0)return a;
        return gcd(b , b%a);
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            int res = 0;
            int i = 0 , j = n-1;
            while(i < j){
                int m = Math.abs(arr[i]-arr[j]);
                res = gcd(res , m);
                i++;
                j--;
            }
            System.out.println(res);
        }
    }
}