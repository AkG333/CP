import java.util.*;
public class B_Olya_and_Game_with_Arrays{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int m = sc.nextInt();
            ArrayList<ArrayList<Integer>> arr = new ArrayList<>();
            int min = Integer.MAX_VALUE , sum = 0 , min2 = Integer.MAX_VALUE;
            for(int i = 0 ; i < m ; i++){
                ArrayList<Integer> temp = new ArrayList<>();
                int n = sc.nextInt();
                for(int j = 0 ; j < n ; j++){
                    int x = sc.nextInt();
                    temp.add(x);
                }
                Collections.sort(temp);
                if(temp.get(0) < min){
                    min = temp.get(0);
                }
                if(temp.get(1) < min2){
                    min2 = temp.get(1);
                }
                sum += temp.get(1);
                arr.add(temp);
            }
            sum = sum - min2 + min;
            System.out.println(sum);
        }
    }
}