class Solution {
    public List<List<String>> groupAnagrams(String[] strAray) {
         Map<String, List<String>> ssMap = new HashMap<>();
         for( String str: strAray) {
            char[] charArray = str.toLowerCase().toCharArray();
            Arrays.sort(charArray);
            String key = String.valueOf(charArray);
            ssMap.computeIfAbsent(key, k -> new ArrayList<String>());
            ssMap.get(key).add(str);
        }

        return new ArrayList<>(ssMap.values());
    }
}
