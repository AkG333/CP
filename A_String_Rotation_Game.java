import java.util.Scanner;
public class A_String_Rotation_Game{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            String s = sc.next();
            char [] arr = s.toCharArray();
            int subs = 1 , i = 1 , maxLen = 1;
            while(i < n){
                int len = 1;
                while(i < n  && arr[i]==arr[i-1]){
                    len++;
                    i++;
                }
                maxLen = len > maxLen? len:maxLen;
                if(i >= n)break;
                subs++;
                i++;
            }
            if(arr[n-1]!=arr[0] && maxLen > 1)System.out.println(subs+1);
            else{
                System.out.println(subs);
            }
        }
    }
}