import java.util.Scanner;
public class B_The_67_th_6_7_Integer_Problem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            long sum = 0;
            int max = Integer.MIN_VALUE;
            for(int i = 0 ; i < 7 ; i++){
                int x = sc.nextInt();
                max = Math.max(x , max);
                sum -= x;
            }
            sum = sum + 2*max;
            System.out.println(sum);
        }
    }
}