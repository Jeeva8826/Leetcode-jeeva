// Last updated: 12/24/2026, 9:57:11 AM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        
4        int left=0;
5        int right=nums.length-1;
6
7        while(left <= right){
8            int mid=left+(right-left)/2;
9            if(nums[mid]==target){
10                return mid;
11            }
12            else if(nums[mid]>target){
13                right=mid-1;
14            }else{
15                left=mid+1;
16            }
17        }
18        return left;
19    }
20}