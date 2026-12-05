class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s);
        int l = 0;
        while (l < sb.length() - 1) {
            boolean flag = Math.abs(sb.charAt(l) - sb.charAt(l + 1)) == 1 || Math.abs(sb.charAt(l) - sb.charAt(l + 1)) == 25;
            if (flag) {
                sb.delete(l, l + 2);
                l = Math.max(0, l - 1);
            } else {
                l++;
            }
        }
        return sb.toString();
    }
}