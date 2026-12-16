// Last updated: 12/16/2026, 11:28:30 AM
1class Solution {
2    public boolean containsDuplicate(int[] nums){
3       HashMap<Integer,Integer> map=new HashMap<>();
4        int n=nums.length;
5        int i=0;
6        while(i<n){
7            if(map.containsKey(nums[i])){
8                int temp=map.get(nums[i]);
9                temp++;
10                map.put(nums[i],temp);
11            }else{
12                map.put(nums[i],1);
13            }
14            i++;
15        }
16        for(int key:map.keySet()){
17            if(map.get(key)>1){
18                return true;
19            }
20        }
21        return false;
22    }
23}
24