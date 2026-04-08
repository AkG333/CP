import java.util.*;
public class A_United_We_Stand{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            int min = Integer.MAX_VALUE;
            for(int i = 0 ; i < n ; i++){
                arr[i] = sc.nextInt();
                if(arr[i] < min)min = arr[i];
            }
            ArrayList<Integer> b = new ArrayList<>();
            ArrayList<Integer> c = new ArrayList<>();
            for(int i = 0 ; i < n ; i++){
                if(arr[i] == min)b.add(arr[i]);
                else c.add(arr[i]);
            }
            if(c.size()==0){
                System.out.println(-1);
            }
            else{
                System.out.printf("%d %d\n" , b.size() , c.size());
                for(int i : b){
                    System.out.print(i+" ");
                }
                System.out.println();
                for(int i : c){
                    System.out.print(i+" ");
                }
                System.out.println();
            }
            t--;
        }
    }
}