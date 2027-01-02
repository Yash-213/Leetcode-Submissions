class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secMax = max;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            boolean flag = Character.isDigit(c);
            if (flag) {
                int n = c - '0';
                if (max < n) {
                    secMax = max;
                    max = n;
                } else if (n != max && secMax < n) {
                    secMax = n;
                }
            }
        }
        return secMax == Integer.MIN_VALUE ? -1 : secMax;
    }
}