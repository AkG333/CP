import java.util.*;

public class B_Flipping_Binary_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int t = sc.nextInt();
        
        for (int test = 0; test < t; test++) {
            int n = sc.nextInt();
            String s = sc.next();

            List<Integer> ones = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '1') {
                    ones.add(i + 1); 
                }
            }
            if(ones.size()==0){
                System.out.println(0);
                continue;
            }
            int cnt = ones.size();
            
            if (cnt == 0) {
                System.out.println(0);
                System.out.println();
                continue;
            }
           
            
            if (cnt % 2 == 1) {
                
                
                if (n % 2 == 1) {
                    if (cnt % 2 == 1) {
                        System.out.println(-1);
                        continue;
                    }
                } else {
                    // even length: each op flips parity → can reach any parity
                    // always possible when n even
                }
            }
            
            // Now construct the solution
            List<Integer> ops = new ArrayList<>();
            
            // Strategy: we will "protect" the positions we choose
            // Each time we choose to protect a '1', we flip everything else → all other 1's become 0, this one stays 1
            // Then we need to deal with the remaining 1
            
            // Beautiful observation for this problem:
            // If we do operation on index i, it's like:
            //   - position i stays the same
            //   - all others are flipped
            
            // To make everything 0:
            // The positions we operate on are exactly the positions that were 1 initially
            // AND we must operate on EVEN number of them if n is odd
            
            // Standard solution pattern:
            if (n % 2 == 0) {
                // When n even → always possible
                // Just operate on ALL positions that are 1
                System.out.println(cnt);
                for (int idx : ones) {
                    System.out.print(idx + " ");
                }
                System.out.println();
            } else {
                // n odd
                // Need even number of 1's
                // We operate on all 1's except possibly two of them
                // But simplest: if even count → operate on all of them
                // Wait no:
                
                // Actually correct way:
                // If we operate on a set S of positions
                // Then for each position j:
                //   final value = initial_j XOR (number of ops that flipped j)
                //   number of ops that flipped j = total ops - (1 if j in S else 0)
                
                // We want final = 0 for all j
                System.out.println();
                // So if j was 0 initially → total_ops - [j in S] must be even
                // if j was 1 initially → total_ops - [j in S] must be odd
                
                // Let x = |S| = number of operations
                
                // Then for original 0 positions: x even or x odd depending on whether in S
                // Simpler known solution:
                
                // When n is odd:
                //   - If number of 1's is odd → impossible
                //   - If even → operate on ALL positions that are 1
                
                if (cnt % 2 == 1) {
                    System.out.println(-1);
                } else {
                    System.out.println(cnt);
                    for (int idx : ones) {
                        System.out.print(idx + " ");
                    }
                    System.out.println();
                }
            }
        }
        
        sc.close();
    }
}