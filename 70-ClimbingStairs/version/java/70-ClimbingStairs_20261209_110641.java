// Last updated: 12/9/2026, 11:06:41 AM
1class Solution {
2    public int climbStairs(int n) {
3        if(n<=2){
4            return n;
5        }
6        int a=1;
7        int b=2;
8
9        for(int i=3;i<=n;i++){
10            int c=a+b;
11            a=b;
12            b=c;
13        }
14        return b;
15    }
16}