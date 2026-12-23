class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int last[] = new int[26];
        Arrays.fill(last, -1);

        long tot =0;
        for(int i=0;i<n;i++){
            int ch = s.charAt(i)-'a';
            int prev = last[ch];
            last[ch]=i;
            tot += (n-i)*1L*(i-prev);

        }
        return tot;
    }
}