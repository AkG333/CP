import java.util.Scanner;
public class A_Ambitious_Kid{
    public static void main(String [] args){
        Scanner A = new Scanner(System.in);
        int n = A.nextInt();
        int [] arr = new int[n];
        for(int i = 0 ; i < n ; i++){
            arr[i] = A.nextInt();
            if(arr[i] < 0)arr[i] *= -1;
        }
        int min = arr[0];
        for(int i = 1 ; i < n ; i++){
            if(arr[i] < min)min = arr[i];
        }
        System.out.println(min);
    }
}