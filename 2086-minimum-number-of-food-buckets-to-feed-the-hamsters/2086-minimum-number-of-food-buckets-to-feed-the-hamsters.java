class Solution {
    public int minimumBuckets(String hamsters) {
        char[] ham = hamsters.toCharArray();
        int n = ham.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (ham[i] != 'H' || (i > 0 && ham[i - 1] == 'P'))
                continue;
            if (i + 1 < n && ham[i + 1] == '.')
                ham[i + 1] = 'P';
            else if (i > 0 && ham[i - 1] == '.')
                ham[i - 1] = 'P';
            else
                return -1;
            count++;
        }

        return count;
    }
}