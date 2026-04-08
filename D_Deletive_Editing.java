import java.util.*;
public class D_Deletive_Editing{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        while(n-- > 0){
            String s = sc.next();
            String t = sc.next();
            int l = s.length();
            int m = t.length();
            int [] freq1 = new int[l];
            for(int i = 0 ; i < l ; i++){
                char ch = s.charAt(i);
                for(int j = i ; j < l ; j++){
                    if(s.charAt(j)==ch){
                        freq1[i]++;
                    }
                }
            }
            int [] freq2 = new int[m];
            for(int i = 0 ; i < m ; i++){
                char ch = t.charAt(i);
                for(int j = i ; j < m ; j++){
                    if(t.charAt(j)==ch){
                        freq2[i]++;
                    }
                }
            }
            int i = 0 , j = 0;
            while(i < l && j < m){
                char first = s.charAt(i) , sec = t.charAt(j);
                if(sec!=first){
                    i++;
                    continue;
                }
                if(freq1[i]==freq2[j]){
                    i++; j++;
                }
                else if(freq1[i] > freq2[j]){
                    i++;
                }
                else{
                    break;
                }
            }
            if(j!=m){
                System.out.println("NO");
            }
            else{
                System.out.println("YES");
            }
        }
    }
}