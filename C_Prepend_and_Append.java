import java.util.Scanner;
public class C_Prepend_and_Append{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            String s = sc.next();
            int i = 0 , j = s.length()-1 , k = 1;
            while(i<=j){
                if(s.charAt(i)==s.charAt(j)){
                    System.out.println((j-i+1));
                    k = 0;
                    break;
                }
                else{
                    i++;
                    j--;
                }
            }
            if(k!=0){
                System.out.println(0);
            }
        }
    }
}
