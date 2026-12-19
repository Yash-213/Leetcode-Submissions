class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int l = 0;
        int i = 0;
        int n = words.length;
        int m = s.length();
        while (l < m && i < n) {
            
            int k = words[i].length();
            for (int j = 0; j < k; j++) {
                if (l >= m || s.charAt(l) != words[i].charAt(j)) 
                    return false;
                l++;
            }
            i++;
        }
        return l == m; 
    }
}