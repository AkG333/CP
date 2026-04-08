import java.util.Scanner;
public class A_Beautiful_Average{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            int max = Integer.MIN_VALUE;
            for(int i = 0 ; i < n ; i++){
                int sum = 0;
                for(int j = i ; j < n ; j++){
                    sum += arr[j];   
                    max = Math.max(sum/(j-i+1) , max);
                }
            }
            System.out.println(max);
        }
    }
}