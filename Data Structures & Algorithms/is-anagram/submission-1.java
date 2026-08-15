class Solution {
    public boolean isAnagram(String str, String str1) {
        char[] charArray = this.stringProcessor(str);
        char[] charArray1 = this.stringProcessor(str1);
        return Arrays.equals(charArray1, charArray);
    }

    private  char[] stringProcessor(String str) {
        char[] charArray = str.toLowerCase().toCharArray();
        Arrays.sort(charArray);
        return charArray;
    }
}
