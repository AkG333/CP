import java.util.*;
public class C_The_67_th_Permutation_Problem{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int a = n;
            ArrayList<Integer> arr = new ArrayList<>();
            for(int i = 1 ; i <= n ; i++){
                arr.add(i);
                arr.add(a+i);
                a++;
                arr.add(a+i);
            }
            for(int num : arr){
                System.out.print(num + " ");
            }
            System.out.println("");
        }

    }
}