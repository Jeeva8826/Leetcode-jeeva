// Last updated: 12/22/2026, 2:33:06 PM
class Solution {
    public boolean threeFibonacciSum(int n) {
        int h = 0,i = 1,j = 1;
        while (true) {
            int sum = h+i+j;
            if(sum==n){
                return true;
            }
            if(sum>n){
                return false;
            }
            h = i;
            i = j;
            j=i+h;
        }
    }
}
