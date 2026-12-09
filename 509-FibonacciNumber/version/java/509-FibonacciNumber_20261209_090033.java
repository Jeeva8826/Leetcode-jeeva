// Last updated: 12/9/2026, 9:00:33 AM
1class Solution {
2    public int fib(int n) {
3        if(n<=1){
4            return n;
5        }
6    
7        int a=0,b=1;
8        for(int i=2;i<=n;i++){
9            int c=a+b;
10            a=b;
11            b=c;  
12        }
13        return b;
14    }
15}