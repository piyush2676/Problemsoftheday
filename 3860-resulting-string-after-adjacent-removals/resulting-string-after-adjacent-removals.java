class Solution {
    public String resultingString(String s) {
        StringBuilder ans = new StringBuilder();
        for(int i = 0 ; i < s.length() ; i++){
            char ch = s.charAt(i);
            int len = ans.length();
            if(len > 0){
                int diff = Math.abs(ans.charAt(len-1)-ch);
                if(diff == 1 || diff == 25) {
                    ans.setLength(len - 1);
                    continue;
                }
            }
            ans.append(ch);
        }
        return ans.toString();
    }
}