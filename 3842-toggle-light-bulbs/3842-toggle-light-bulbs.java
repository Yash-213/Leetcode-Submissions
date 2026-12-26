class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> set = new HashSet<>();
        
        for (int bulb : bulbs) 
            if (!set.add(bulb)) 
                set.remove(bulb);

        return set.stream().sorted().toList();
    }
}