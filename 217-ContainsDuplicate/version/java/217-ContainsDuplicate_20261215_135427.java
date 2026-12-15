// Last updated: 12/15/2026, 1:54:27 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums){
3        Arrays.sort(nums);
4        for(int i=1;i<nums.length;i++){
5           
6                if(nums[i]==nums[i-1]){
7                    return true;
8                }
9            }
10            
11        
12        return false;
13    
14    }
15}
16