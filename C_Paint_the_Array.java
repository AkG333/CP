import java.util.Scanner;
public class C_Paint_the_Array{
    public static int gcd(int a , int b){
        if(a==0)return b;
        return gcd(b%a , a);
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            int gcd1 = arr[0];
            int gcd2 = arr[1];
            for(int i = 0 ; i < n ; i+=2){
                gcd1 = gcd(gcd1 , arr[i]);
            }
            for(int i = 1 ; i < n ; i+=2){
                gcd2 = gcd(gcd2 , arr[i]);
            }
            boolean flag = true;
			for (int i = 0; i < n; i += 2) { 
				if (arr[i] % gcd2 == 0) { 
					flag = false;
					break;
				}
			}
            if (flag) {
				System.out.println(gcd2); 
				continue;
			}
            flag = true;
			for (int i = 1; i < n; i += 2) { 
				if (arr[i] % gcd1 == 0) { 
					flag = false;
					break;
				}
			}
			if (flag) {
				System.out.println(gcd1); 
			} else {
				System.out.println(0); 
			}
        }
    }
}