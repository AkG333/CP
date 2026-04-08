import java.util.*;
public class A_Unit_Array{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int neg = 0 , pos = 0;
            for(int i = 0 ; i < n ; i++){
                int k = sc.nextInt();
                if(k==-1)neg++;
                else pos++;
            }
            int res = 0;
            while(pos<neg){
                pos++;
                neg--;
                res++;
            }
            if(neg%2==1)res++;
            System.out.println(res);
        }
    }
}