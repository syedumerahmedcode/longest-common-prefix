import java.util.Arrays;

public class App {
    public static void main(String[] args) throws Exception {
        /**
         * Write a function to find the longest common prefix string amongst an array of
         * strings.
         * 
         * If there is no common prefix, return an empty string "".
         * 
         * 
         * 
         * Example 1:
         * 
         * Input: strs = ["flower","flow","flight"]
         * Output: "fl"
         * 
         * Example 2:
         * 
         * Input: strs = ["dog","racecar","car"]
         * Output: ""
         * Explanation: There is no common prefix among the input strings.
         * 
         */
        System.out.println("Hello, World!");
        String[] firstInput = { "flower", "flow", "flight" };
        Solution solution = new Solution();
        String result = solution.longestCommonPrefix(firstInput);
        System.out.println(
                "The given input is:" + Arrays.toString(firstInput) + " and the longest common prefix is: " + result);

        String[] secondInput = { "dog", "racecar", "car" };
        result = solution.longestCommonPrefix(secondInput);
        System.out.println(
                "The given input is:" + Arrays.toString(secondInput) + " and the longest common prefix is: " + result);
    }
}
