import java.util.Scanner;
public class B_Expansion_Plan_2{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int x = sc.nextInt();
            int y = sc.nextInt();
            x = Math.abs(x);
            y = Math.abs(y);
            String s = sc.next();
            int diag = 0 , adj = 0;
            for(int i = 0 ; i < n ; i++){
                if(s.charAt(i)=='8')diag++;
                else adj++;
            }
            int a = 0 , b = 0;
            if(diag >= y){
                diag -= y;
                a = y;
                b = y;
                adj += diag;
            }
            else{
                a = diag;
                b = diag;
            }
            int verSteps = y - b;
            int horSteps = x - a;
            int left = verSteps + horSteps;
            if(left <= adj){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}