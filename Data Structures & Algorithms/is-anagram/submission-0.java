class Solution {
    public boolean isAnagram(String str, String str1) {
        char[] charArray = str.toLowerCase().toCharArray();
        Arrays.sort(charArray);
        System.out.println(charArray);

        char[] charArray1 = str1.toLowerCase().toCharArray();
        Arrays.sort(charArray1);
        System.out.println(charArray1);

        return Arrays.equals(charArray1, charArray);
    }
}
