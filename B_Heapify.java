import java.util.Scanner;
public class B_Heapify{
    public static boolean check(int curr , int correct , int n){
        if(curr==correct)return true;
        if(curr < correct){
            while(curr < n){
                curr *= 2;
                if(curr==correct)return true;
            }
        }
        else{
            while(curr>=0){
                curr /= 2;
                if(curr==correct)return true;
            }
        }
        return true;
    }
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++)arr[i] = sc.nextInt();
            boolean flag = true;
            for(int i = 0 ; i < n/2 ; i++){
                int curr = i;
                int correct = arr[i]-1;
                if(!check(curr , correct , n)){
                    flag = false;
                    break;
                }
            }
            if(flag)System.out.println("YES");
            else{
                System.out.println("NO");
            }
        }
        
    }
}