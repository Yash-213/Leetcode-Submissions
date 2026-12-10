class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) 
            map.put(nums[i], i);
            
            
        for(int[] ope : operations){
            int target = ope[0];
            int upt = ope[1];
            
            if(map.containsKey(target)) {
                int pos = map.get(target);
                nums[pos] = upt;
                map.put(upt, map.remove(target));
            }
        }
        return nums;
    }
}