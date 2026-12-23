// Last updated: 12/23/2026, 9:13:51 AM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        
4        List<Integer> result=new ArrayList<>();
5        HashSet<Integer> set=new HashSet<>();
6
7        for(int num:nums){
8            set.add(num);
9        }
10        for(int i=1;i<=nums.length;i++){
11            if(!set.contains(i)){
12                result.add(i);
13        }
14    }
15    return result;
16  
17    }
18}