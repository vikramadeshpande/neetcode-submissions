class Solution {
    public boolean isPalindrome(String s) {
        String reverse = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        int start = 0;
        int end = reverse.length() - 1;

        while ( start < end ) {
            if (reverse.charAt(start) != reverse.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }
}
