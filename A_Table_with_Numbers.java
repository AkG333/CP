import java.util.*;
public class A_Table_with_Numbers{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int h = sc.nextInt();
            int l = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++)arr[i] = sc.nextInt();
            Arrays.sort(arr);
            int i = 0 , j = n-1;
            long sum = 0;
            while(i < j){
                if(arr[i] <= h && arr[j] <= l){
                    sum++;
                    i++;
                    j--;
                }
                else if(arr[j] <= h && arr[i] <= l){
                    sum++;
                    i++;
                    j--;
                }
                else j--;
            }
            System.out.println(sum);
        }
    }
}