// Last updated: 12/9/2026, 9:35:13 AM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3        
4        if(s.length()!=t.length()){
5            return false;
6        }
7        char[] a=s.toCharArray();
8        char[] b=t.toCharArray();
9        
10        Arrays.sort(a);
11        Arrays.sort(b);
12
13        if(Arrays.equals(a,b)){
14            return true;
15        }else{
16            return false;
17
18    }
19}
20}