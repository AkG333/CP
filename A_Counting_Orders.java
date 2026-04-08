import java.util.*;
public class A_Counting_Orders{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr1 = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr1[i] = sc.nextInt();
            }
            int [] arr2 = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr2[i] = sc.nextInt();
            }
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            int i = 0 , j = 0 , flag = 1;
            long res = 1;
            while(i < n){
                while(j < n && arr2[j] < arr1[i]){
                    j++;
                }
                int diff = j-i;
                if(diff<=0){
                    flag = 0;
                    break;
                }
                i++;
                res *= diff;
            }
            if(flag==0){
                System.out.println(0);
            }
            else{
                System.out.println(res);
            }
        }
    }
}