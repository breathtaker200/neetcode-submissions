class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String t = "";
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (String.valueOf(ch).matches("[a-zA-Z0-9]")) {
                t = t + s.charAt(i);
            }
        }

        int p = t.length() - 1;
        for(int i = 0; i < t.length() / 2; i++){
            if(t.charAt(i) != t.charAt(p)){
                return false;
            }
            p--;
        }

        return true;
    }
}
