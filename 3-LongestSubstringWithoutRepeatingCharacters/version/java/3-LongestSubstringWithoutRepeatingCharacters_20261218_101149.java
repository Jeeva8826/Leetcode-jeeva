// Last updated: 12/18/2026, 10:11:49 AM
1class Solution {
2    public int lengthOfLongestSubstring(String s) {
3        HashMap<Character,Integer> map=new HashMap<>();
4
5        int left=0;
6        int max=0;
7
8        for(int right=0;right<s.length();right++){
9            char ch=s.charAt(right);
10            if(map.containsKey(ch)){
11                left=Math.max(left,map.get(ch)+1);
12            }
13            map.put(ch,right);
14            max=Math.max(max,right-left+1);
15        }
16        return max;
17        
18    }
19}