import java.util.*;
// valley pattern 1 member
// mountain pattern 2 member


public class D1143 {
    static final long MOD = 998244353;
    static long fact(int n){
        long ans = 1;
        for (int i = 2; i <= n; i++) {
            ans = (ans * i) % MOD;
        }
        return ans;
    }
    static long ncr(int n , int r){
        return fact(n)/(fact(r)*fact(n-r));
    }
    static int power(int n){
        int ans =0;
        while(n%2==0){
            ans++;
            n = n/2;
        }
        return ans;
    }
    static int find(int x, int[] parent) {
        int root = x;

        while (parent[root] != root) {
            root = parent[root];
        }

        while (parent[x] != x) {
            int next = parent[x];
            parent[x] = root;
            x = next;
        }

        return root;
    }

    static void solve(Scanner sc) {

        int n = sc.nextInt();

        int[] zp = new int[n];

        for (int i = 0; i < n; i++) {
            zp[i] = sc.nextInt();
        }

        Arrays.sort(zp);

        HashSet<Integer> used = new HashSet<>();

        int[] parent = new int[n + 100];

        for (int i = 0; i < parent.length; i++) {
            parent[i] = i;
        }

        long mz = 0;

        for (int i = 0; i < n; i++) {

            int x = zp[i];
            long moves = 0;

            // Continue jumping while the current
            // non-power-of-two position is occupied.
            while ((x & (x - 1)) != 0 && used.contains(x)) {

                x += (x & -x);
                moves++;
            }

            // If x is a power of two, use DSU.
            if ((x & (x - 1)) == 0) {

                int k = Integer.numberOfTrailingZeros(x);

                int free = find(k, parent);

                moves += free - k;

                // Mark this power of two as occupied.
                parent[free] = find(free + 1, parent);

            } else {

                // Occupy the non-power-of-two position.
                used.add(x);
            }

            mz += moves;
        }

        System.out.println(mz);
    }

        
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            solve(sc);
        }
        sc.close();
    }
}
