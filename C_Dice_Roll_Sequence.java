import java.util.Scanner;
public class C_Dice_Roll_Sequence{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] seq = new int[n];
            for(int i = 0 ; i < n ; i++){
                seq[i] = sc.nextInt();
            }
            int res = 0 , i = 0;
            while(i < n-1){
                int curr = seq[i] , next = seq[i+1];
                if((curr==2 && next==5) || (curr==5 && next==2)){
                    res++;
                    i++;
                }
                else if((curr==1 && next==6) || (curr==6 && next==1)){
                    res++;
                    i++;
                }
                else if((curr==3 && next==4) || (curr==4 && next==3)){
                    res++;
                    i++;
                }
                else if(curr==next){
                    res++;
                    i++;
                }
                i++;
            }
            System.out.println(res);
        }
    }
}