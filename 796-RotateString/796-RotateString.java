// Last updated: 12/22/2026, 2:35:25 PM
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()){
            return false;
        }

        String doubled=s+s;
        return doubled.contains(goal);
    }
}