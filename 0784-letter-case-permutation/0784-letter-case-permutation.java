class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        helper(s, 0, new StringBuilder(), ans);
        return ans;
    }
    public void helper(String s, int i, StringBuilder curr, List<String> ans) {
        if(i == s.length()){
            ans.add(curr.toString());
            return;
        }
        char ch = s.charAt(i);

        if(Character.isLetter(ch)) {

            curr.append(Character.toLowerCase(ch));
            helper(s, i + 1, curr, ans);
            curr.deleteCharAt(curr.length() - 1);

            curr.append(Character.toUpperCase(ch));
            helper(s, i + 1, curr, ans);
            curr.deleteCharAt(curr.length() - 1);

        }
        else {
            curr.append(ch);
            helper(s, i + 1, curr, ans);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}