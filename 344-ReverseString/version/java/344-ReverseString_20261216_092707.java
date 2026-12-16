// Last updated: 12/16/2026, 9:27:07 AM
1class Solution {
2    public void reverseString(char[] s) {
3        int left=0;
4        int right=s.length-1;
5        int i=0;
6        for(i=0;i<s.length-1;i++){
7            if(left<right){
8                char temp=s[left];
9                s[left]=s[right];
10                s[right]=temp;
11                left++;
12                right--;
13            }
14        }
15    }
16}