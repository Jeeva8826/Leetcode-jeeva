// Last updated: 12/21/2026, 9:37:41 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count=0;
4
5        int res=0;
6        for(int num:nums){
7            if (num==0){
8                count=0;
9            }else{
10                count++;
11            }
12            if(res<count){
13                res=count;
14            }
15        }
16       return res;
17    }
18}