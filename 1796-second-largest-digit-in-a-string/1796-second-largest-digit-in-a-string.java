class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secMax = max;
        for (char c : s.toCharArray()) {
            int n = c - '0';
            if (n <= 9 && n > max) {
                secMax = max;
                max = n;
            } else if (n <= 9 && n != max && n > secMax) { 
                secMax = n;
            }
        }
        return secMax == Integer.MIN_VALUE ? -1 : secMax;
    }
}