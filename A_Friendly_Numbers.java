import java.util.Scanner;
public class A_Friendly_Numbers{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int x = sc.nextInt();
            if(x%9==0){
                System.out.println(10);
            }
            else{
                System.out.println(0);
            }
        }
    }
}