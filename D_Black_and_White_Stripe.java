import java.util.Scanner;
public class D_Black_and_White_Stripe{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            String s = sc.next();
            int i = 0 , j = 0 , count = 0;
            while(j < k){
                if(s.charAt(j)=='W'){
                    count++;
                }
                j++;
            }
            int min = count;
            while(j < n){
                if(s.charAt(j)=='W')count++;
                if(s.charAt(i)=='W')count--;
                i++;
                j++;
                min = min < count? min : count;
            }
            System.out.println(min);
        }
    }
}