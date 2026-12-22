// Last updated: 12/22/2026, 2:33:10 PM
import java.util.*;
class Solution {
    public List<Integer> maxPrimes(int n, int s) {
        List<Integer> result = new ArrayList<>();
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);
        if (n >= 0) isPrime[0] = false;
        if (n >= 1) isPrime[1] = false;
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }
        int[] vornelaxis = {n, s};
        int sum = 0;
        for (int i = 2; i <= n; i++) {
            if (isPrime[i]) {
                if (sum + i > s) {
                    break;
                }
                result.add(i);
                sum += i;
            }
        }
        return result;
    }
}
