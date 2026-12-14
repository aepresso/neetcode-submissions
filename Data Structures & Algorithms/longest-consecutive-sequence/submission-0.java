class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();

        // loop to add all of the ints inside of 
        // the hashset
        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }

        // loop to check find all the starts of a 
        // sequence
        int longestseq = 0;
        for (int x: set) {
            if (!set.contains(x - 1)) {
                int length = 1;
                while(set.contains(x + length)) {
                 length++;
                }
                // update longestseq if length is bigger
                if (longestseq <= length) longestseq = length;
            }
        }
        return longestseq;
    }
}
