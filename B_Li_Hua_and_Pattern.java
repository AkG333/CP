import java.util.Scanner;
public class B_Li_Hua_and_Pattern{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            int n = sc.nextInt();
            int k = sc.nextInt();
            int [][] grid = new int[n][n];
            for(int i = 0 ; i < n ; i++){
                for(int j = 0 ; j < n ; j++){
                    grid[i][j] = sc.nextInt();
                }
            }
            int i = 0 , j = n-1 , conflicts = 0 , mid = (int)Math.ceil(n/2);
            while(i <= j){
                if(i==j){
                    for(int c = 0 ; c < mid ; c++){
                        if(grid[i][c]!=grid[j][n-c-1]){
                            conflicts++;
                        }
                    }
                    break;
                }
                for(int c = 0 ; c < n ; c++){
                    if(grid[i][c]!=grid[j][n-c-1]){
                        conflicts++;
                    }
                }
                i++;
                j--;
            }
            if(conflicts > k)System.out.println("NO");
            else{
                int temp = k - conflicts;
                if(temp%2==0)System.out.println("YES");
                else{
                    if(n%2==0)System.out.println("NO");
                    else System.out.println("YES");
                }
            }
        }
    }
}