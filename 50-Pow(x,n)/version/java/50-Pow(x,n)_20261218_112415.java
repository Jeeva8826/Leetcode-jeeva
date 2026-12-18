// Last updated: 12/18/2026, 11:24:15 AM
1class Solution {
2    public double myPow(double x, int n) {
3
4        long power = n;
5
6        if (power < 0) {
7            x = 1 / x;
8            power = -power;
9        }
10
11        double result = 1;
12
13        while (power > 0) {
14
15            // If power is odd
16            if (power % 2 == 1) {
17                result *= x;
18            }
19
20            x *= x;      // Square x
21            power /= 2;  // Divide power by 2
22        }
23
24        return result;
25    }
26}