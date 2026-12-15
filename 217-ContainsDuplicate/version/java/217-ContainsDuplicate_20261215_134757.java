// Last updated: 12/15/2026, 1:47:57 PM
1
2
3class Solution {
4    public boolean containsDuplicate(int[] nums) {
5        HashSet<Integer> set = new HashSet<>();
6
7        for (int num : nums) {
8            if (!set.add(num)) {
9                return true;
10            }
11        }
12
13        return false;
14    }
15}