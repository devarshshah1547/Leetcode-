
class Solution {
    public String longestCommonPrefix(String[] strs) {

        String ans = "";

        if (strs.length == 0)
            return "";

        int minLen = strs[0].length();

        for (int j = 0; j < strs.length; j++) {
            minLen = Math.min(minLen, strs[j].length());
        }

        for (int i = 0; i < minLen; i++) {

            boolean match = true;

            for (int j = 0; j < strs.length; j++) {

                if (strs[0].charAt(i) != strs[j].charAt(i)) {
                    match = false;
                    break;
                }
            }

            if (match) {
                ans += strs[0].charAt(i);
            } else {
                return ans;
            }
        }

        return ans;
    }
}
