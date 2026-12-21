// Last updated: 12/21/2026, 11:29:11 AM
1/*
2class Solution {
3    public int missingNumber(int[] nums) {
4        int n=nums.length;
5
6        int expectedsum= n * ( n + 1 ) / 2;
7        int actualsum=0;
8
9        for(int num:nums){
10           
11            actualsum+=nums;
12        }
13        return expectedsum-actualsum;
14    }
15}
16*/
17class Solution {
18    public int missingNumber(int[] nums) {
19        int n = nums.length;
20
21        int expectedSum = n * (n + 1) / 2;
22        int actualSum = 0;
23
24        for (int num : nums) {
25            actualSum += num;
26        }
27
28        return expectedSum - actualSum;
29    }
30}