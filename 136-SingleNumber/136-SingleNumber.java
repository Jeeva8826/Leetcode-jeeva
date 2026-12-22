// Last updated: 12/22/2026, 2:37:25 PM
class Solution {
    public int singleNumber(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        int i=0;
        while(i<n){
            if(map.containsKey(nums[i])){
                int curr=map.get(nums[i]);
                curr++;
                map.put(nums[i],curr);
            }else{
                map.put(nums[i],1);
            }
            i++;
        }
        
        for(int key:map.keySet()){
            if(map.get(key)==1){
                return key;
            }
        }
        return -1;
       
    }
}