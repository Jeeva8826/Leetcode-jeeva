// Last updated: 12/22/2026, 2:33:53 PM
class Solution {
    public int largestAltitude(int[] gain) {
        int altitude=0;
        int highest=0;

        for(int i=0;i<gain.length;i++){
            altitude=altitude+gain[i];

            if(altitude > highest){
                highest=altitude;
            }
        }
        return highest;
    }
}