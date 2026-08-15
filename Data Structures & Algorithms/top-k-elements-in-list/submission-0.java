class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Long> map = IntStream.of(nums).boxed()
                .collect(Collectors.groupingBy (i -> i, Collectors.counting()));
        return map.entrySet().stream()
                .sorted((a,b) -> b.getValue().compareTo(a.getValue()))
                .limit(k)
                .mapToInt(Map.Entry::getKey)
                .toArray();
    }
}
