import java.util.*;
public class G_1_Teleporters_Easy_Version{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int  t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int c = sc.nextInt();
            long [] sum = new long[n];
            for(int i = 0 ; i < n ; i++){
                int x = sc.nextInt();
                sum[i] = x + i + 1;
            }
            Arrays.sort(sum);
            int count = 0;
            for(int i = 0 ; i < n ; i++){
                if(sum[i] <= c){
                    count++;
                    c -= sum[i];
                }
            }
            System.out.println(count);
        }
    }
}