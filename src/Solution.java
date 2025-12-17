public class Solution {

    public String longestCommonPrefix(String[] strs) {
        /**
         * Checking edge cases
         */
        if (strs == null || strs.length == 0) {
            return "";
        }
        /**
         * Start with the assumption that the first sting in the array is the longest
         * common prefix and set it as our default value of prefix.
         * 
         * As in, we mark the evry first elemnt in our array as by default prefix.
         */
        String prefix = strs[0];
        /**
         * Compare prefix with each value in the array
         * Why i = 1? Because i=0 is set as prefix value so it is already accounted for.
         */
        for (int i = 1; i < strs.length; i++) {
            /**
             * Narrow down the prefix with each comparison.
             */
            while (strs[i].indexOf(prefix) != 0) {
                /**
                 * Shorten the prefix by one character from the end
                 */
                prefix = prefix.substring(0, prefix.length() - 1);

                /**
                 * If the prefix becomes empty, then there is no common prefix
                 */
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        /**
         * Thsi step means we have iterated over the complete loop and have found some
         * prefix value which is present in all strings present in the given array.
         * Hence, we return the current state of prefix variable as our answer.
         */
        return prefix;
    }
}
