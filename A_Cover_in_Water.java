import java.util.Scanner;
public class A_Cover_in_Water{
    public static void main(String [] args){
        Scanner A = new Scanner(System.in);
        int T = A.nextInt();
        while(T>0){
            int n = A.nextInt();
            String s = A.next();
            char [] arr = s.toCharArray();
            int res = 0 , cnt = 0 , flag = 0;
            for(int i = 0; i < n ; i++){
                while(i<n && arr[i]=='.'){
                    cnt++;
                    if(cnt==3){
                        flag = 1;
                        break;
                    }
                    i++;
                }
                res += cnt;
                cnt = 0;
            }
            if(flag==1){
                System.out.println(2);
            }
            else System.out.println(res);
            T--;
        }
    }
}