class Solution {
    public int[] findingUsersActiveMinutes(int[][] logs, int k) {
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();

        for (int[] log : logs) {
            map.putIfAbsent(log[0], new HashSet<>());
            map.get(log[0]).add(log[1]);
        }

        int[] ans = new int[k];

        for (HashSet<Integer> minutes : map.values()) {
            int count = minutes.size();
            ans[count - 1]++;
        }

        return ans;
    }
}
