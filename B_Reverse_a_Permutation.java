import java.util.Scanner;
public class B_Reverse_a_Permutation{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
            }
            int i = 0;
            while(i < n){
                if(arr[i] != (n-i)){
                    break;
                }
                i++;
            }
            int find = n-i;
            if(i==n){
                for(i = 0 ; i < n ; i++){
                    System.out.print(arr[i]+" ");
                }
                System.out.println();
            }
            else{
                int j = i+1;
                for(; j < n ; j++){
                    if(arr[j]==find){
                        break;
                    }
                }
                while(i < j){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    i++;
                    j--;
                }
                for(i = 0 ; i < n ; i++){
                    System.out.print(arr[i]+" ");
                }
                System.out.println();
            }
        }
    }
}