import java.util.*;

public class F_Eating_Candies{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            HashMap<Long , Integer> map1 = new HashMap<>();
            HashMap<Long , Integer> map2 = new HashMap<>();
            long sum = 0;
            for(int i = 0 ; i < n ; i++){
                sum += arr[i];
                map1.put(sum , i+1);
            }
            sum = 0;
            for(int i = n-1 ; i > 0 ; i--){
                sum += arr[i];
                map2.put(sum , n-i);
            }
            int res = 0; 
            for(long k : map1.keySet()){
                int i = map1.get(k);
                if(map2.containsKey(k)){
                    int j = map2.get(k);
                    if(i+j <= n)res = Math.max(i+j , res);
                }
            }
            System.out.println(res);
        }
    }
}