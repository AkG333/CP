import java.util.*;
public class B_Array_Cloning_Technique{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            Arrays.sort(arr);
            int fx = 1 , opr = 0 , count = 1;
            for(int i = 1 ; i < n ; i++){
                if(arr[i]==arr[i-1]){
                    count++;
                }
                else{
                    fx = Math.max(count , fx);
                    count = 1;
                }
            }
            fx = Math.max(count , fx);
            int x = n - fx;
            while(x > 0){
                opr += 1;
                if(fx <= x){
                    opr += fx;
                    x = x-fx;
                    fx = 2*fx;
                }
                else{
                    opr += x;
                    break;
                }
            }
            System.out.println(opr);
        }
    }
}