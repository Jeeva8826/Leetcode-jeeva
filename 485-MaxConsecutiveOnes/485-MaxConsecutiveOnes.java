// Last updated: 12/22/2026, 2:36:01 PM
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;

        int res=0;
        for(int num:nums){
            if (num==0){
                count=0;
            }else{
                count++;
            }
            if(res<count){
                res=count;
            }
        }
       return res;
    }
}