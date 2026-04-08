import java.util.Scanner;

public class A_Game_with_Integers {
    public static void main(String[] args) {
        Scanner A = new Scanner(System.in);
        int T = A.nextInt();
        while(T>0){
            int n = A.nextInt();
            if((n+1)%3==0 || (n-1)%3==0)System.out.println("First");
            else System.out.println("Second");
            T--;
        }
    }
}