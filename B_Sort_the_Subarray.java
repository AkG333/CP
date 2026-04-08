import java.util.Scanner;
public class B_Sort_the_Subarray{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while(T-- > 0){
            int n = sc.nextInt();
            int [] arr = new int[n];
            for(int i = 0 ; i < n ; i++)arr[i] = sc.nextInt();
            int [] arr2 = new int[n];
            for(int i = 0 ; i < n ; i++)arr2[i] = sc.nextInt();
            int res = 0;
            int i = 0 , j = n-1;
            while(i<j && arr[i]==arr2[i])i++;
            while(i<j && arr[j]==arr2[j])j--;
            while (i >= 0) {
			if (arr2[i] <= arr2[i + 1]) {
				i--;
			} else {
				break;
			}
		    }
		    while (j < n) {
			if (arr2[j] >= arr2[j - 1]) {
				j++;
			} else {
				break;
			}
		    }
            
        }
    }
};