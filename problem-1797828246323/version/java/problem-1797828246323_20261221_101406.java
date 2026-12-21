// Last updated: 12/21/2026, 10:14:06 AM
1class Solution {
2    public int thirdMax(int[] nums) {
3       long first=Long.MIN_VALUE;
4       long second=Long.MIN_VALUE;
5       long third=Long.MIN_VALUE;
6
7       for(int num:nums){
8        if(num>first){
9            third=second;
10            second=first;
11            first=num;
12        }else if(first >num && num>second){
13            third=second;
14            second=num;
15        }else if(second >num && num>third){
16            third=num;
17        }
18       }
19
20       return third !=Long.MIN_VALUE ? (int) third :(int) first;
21    }
22}