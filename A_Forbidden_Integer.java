import java.util.*;
public class A_Forbidden_Integer{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int x = sc.nextInt();
            if(x!=1){
                System.out.println("Yes");
                System.out.println(n);
                for(int i = 0 ; i < n ; i++){
                    System.out.print(1+" ");
                }
            }
            else{
                if(k==2){
                    if(n%2==0){
                        System.out.println("No");
                    }
                    else{
                        System.out.println("Yes");
                        System.out.println(n/2);
                        while(n > 0){
                            n = n/2;
                            System.out.print(2+" ");
                        }
                        System.out.println();
                    }
                }
                else{
                    if((n-2)%3==0){
                        System.out.println(1+n/3);
                        System.out.print(2+" ");
                        n = n-2;
                        while(n > 0){
                            n = n/3;
                            System.out.print(3+" ");
                        }
                        System.out.println();
                    }
                    else{
                        System.out.println(2+n/3);
                        System.out.print(2+" ");
                        System.out.print(2+" ");
                        n = n-4;
                        while(n > 0){
                            n = n/3;
                            System.out.print(3+" ");
                        }
                        System.out.println();
                    }
                }
            }
        }
    }
}