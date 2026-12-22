// Last updated: 12/22/2026, 2:36:37 PM
class Solution {
    public boolean isPowerOfTwo(int n) {
        for(int i=0;i<32;i++){
            if(n==Math.pow(2,i)){
                return true;
            }
            else if(Math.pow(2,i)>n){
                return false;
            }
        }
        return false;
    }
}