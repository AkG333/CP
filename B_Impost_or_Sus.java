import java.util.Scanner;
public class B_Impost_or_Sus{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            String s = sc.next();
            char [] arr = s.toCharArray();
            int n = arr.length;
            int count = 0;
            if(n==1){
                System.out.println(0);
                continue;
            }
            if(arr[0]=='u'){
                arr[0] = 's';
                count++;
            }
            if(arr[n-1]=='u'){
                arr[n-1] = 's';
                count++;
            }
            for(int i = 1 ; i < n-1 ; i++){
                if(arr[i]=='u'){
                    if(arr[i-1]=='s' && arr[i+1]=='u'){
                        arr[i+1] = 's';
                        count++;
                    }
                }
            }
            System.out.println(count);
        }
    }
    
}