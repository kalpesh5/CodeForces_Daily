import java.util.*;
/*  
    nlogn
 
 
*/
 
public class C1139 {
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
    static void solve(Scanner sc) {
        int n = sc.nextInt();
        long[] arr = new long[n];
        long total = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLong();
            total += arr[i];
        }
        long[] suf = new long[n];
        for (int i = n - 1; i >= 0; i--) {
            suf[i] = arr[i] + (i + 1 < n ? suf[i + 1] : 0);
        }
        HashMap<Long, Integer> map = new HashMap<>();
        for (int i = 2; i < n; i++) {
            map.put(suf[i], map.getOrDefault(suf[i], 0) + 1);
        }
        long ans = 0;
        long prefix = 0;
        for (int i = 0; i <= n - 3; i++) {
            prefix += arr[i];
            long x = prefix + 1;
            long y = total + 1;
            if (x == 0) {
                if (y == 0) {
                    ans += n - i - 2;
                }
            } else if (y % x == 0) {
                long required = y / x - 1;
                ans += map.getOrDefault(required, 0);
            }
            int removeIndex = i + 2;
            long s = suf[removeIndex];
            map.put(s, map.get(s) - 1);
        }
 
        System.out.println(ans);
    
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