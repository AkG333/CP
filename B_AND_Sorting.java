import java.util.Scanner;
public class B_AND_Sorting{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            int i = 0 , j = n-1;
            
            while(arr[i]==i)i++;
            while(arr[j]==j)j--;
            
            int res = arr[i++];
            while(i <= j){
                if(arr[i]!=i){
                    res = res & arr[i];
                }
                i++;
            }
            System.out.println(res);
        }
    }
}