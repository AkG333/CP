import java.util.HashMap;
import java.util.Scanner;
public class B_Array_and_Permutation{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] p = new int[n];
            int [] a = new int[n];
            for(int i = 0 ; i < n ; i++)p[i] = sc.nextInt();
            for(int i = 0 ; i < n ; i++)a[i] = sc.nextInt();
            HashMap<Integer , Integer> map = new HashMap<>();
            for(int i = 0 ; i < n ; i++){
                map.put(p[i] , i);
            }
            int max = -1 , flag = 1;
            for(int i = 0 ; i < n ; i++){
                int idx = map.get(a[i]);
                if(idx < max){
                    flag = 0;
                    break;
                }
                max = idx;
            }
            if(flag==1){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}