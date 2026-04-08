import java.util.Scanner;
public class B_Mickey_Mouse_Constructive{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int x = sc.nextInt();
            int y = sc.nextInt();
            int res = Math.abs(x-y);
            if(res==0)res = 1;
            else{
                if(res%2==0){
                    
                }
            }
            System.out.println(res);
            for(int i = 0 ; i < x ; i++){
                System.out.print(1 + " ");
            }
            for(int i = 0 ; i < y ; i++){
                System.out.print(-1 + " ");
            }
            System.out.println();
        }
    }
}