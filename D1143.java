import java.util.*;
// valley pattern 1 member
// mountain pattern 2 member

/* 
    A. 
    import java.util.HashMap;
import java.util.Scanner;
 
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
    static void solve(Scanner sc) {
        int a = sc.nextInt();
        int d = sc.nextInt();
        int l = sc.nextInt();
        int r = sc.nextInt();
        int k = sc.nextInt();
        int curr = a;
        for (int i = 1; i <= k; i++) {
            if (curr >= l && curr <= r) {
                curr = r + 1;
            }
            if (i == k) {
                System.out.println(curr);
                return;
            }
            curr += d;
        }
        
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

    B.
    import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.*;
 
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
    static void solve(Scanner sc) {
        int n = sc.nextInt();
        int m = sc.nextInt();
        ArrayList<String> st = new ArrayList<>();
        for(int i=0; i<n; i++){
            st.add(sc.next());
        }
        Collections.sort(st);
        // for(int i=0; i<n; i++){
        //     System.out.println(st.get(i));
        // }
        for(int j=0; j<m;j++){
            boolean flag = true;
            for(int i=0; i<n; i++){
                if(st.get(i).charAt(j)=='#') {
                    if(flag == false){
                        System.out.println("NO");
                        return;
                    }
                    continue;
                }
                else{
                    flag = false;
                }
            }
        }
        System.out.println("YES");
        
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


    C.
    import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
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
    static void solve(Scanner sc) {
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int temp = 0;
        if (n == 1) {
            System.out.println(1);
            return;
        }
        for (int i = 0; i < n - 1; i++) {
            if (Math.abs(arr[i] - arr[i + 1]) > 1) {
                System.out.println(-1);
                return;
            }
        }
        if (arr[0] <= arr[1]) {
            temp++;
        }
        if (arr[n - 1] <= arr[n - 2]) {
            temp++;
        }
        for (int i = 1; i < n - 1; i++) {
            if (arr[i] <= arr[i - 1] &&
                arr[i] <= arr[i + 1]) {
                temp++;
            }
        }
        System.out.println(temp);
 
 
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


*/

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
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        HashSet<Integer> pres = new HashSet<>();
        int[] up = new int[n + 100];
        for (int i = 0; i < up.length; i++) {
            up[i] = i;
        }
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int x = arr[i];
            long moves = 0;
            while ((x & (x - 1)) != 0 && pres.contains(x)) {
                x += (x & -x);
                moves++;
            }
            if ((x&(x - 1))==0) {
                int k = Integer.numberOfTrailingZeros(x);
                int free = find(k, up);
                moves += free - k;
                up[free] = find(free + 1, up);

            } else {
                pres.add(x);
            }
            ans += moves;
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
