// Last updated: 12/22/2026, 2:33:29 PM
import java.util.*;

class Solution {
    public int maxFrequencyElements(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency of each element
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = 0;

        // Find maximum frequency
        for (int freq : map.values()) {
            maxFreq = Math.max(maxFreq, freq);
        }

        int total = 0;

        // Add frequencies equal to maximum frequency
        for (int freq : map.values()) {
            if (freq == maxFreq) {
                total += freq;
            }
        }

        return total;
    }
}