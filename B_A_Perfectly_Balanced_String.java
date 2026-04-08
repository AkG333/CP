import java.util.*;
public class B_A_Perfectly_Balanced_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            String s = sc.next();
            HashSet<Character> set = new HashSet<>();
            for(int i = 0 ; i < s.length() ; i++){
                char ch = s.charAt(i);
                set.add(ch);
            }
            if(set.size()==1){
                System.out.println("YES");
            }
            else{
                int k = set.size();
                boolean flag = true;
                for(int i = 0 ; i+k < s.length() ; i++){
                    if(s.charAt(i)!=s.charAt(i+k)){
                        flag = false;
                        break;
                    }
                }
                if(flag){
                    System.out.println("YES");
                }
                else{
                    System.out.println("NO");
                }
            }
        }
    }
}
