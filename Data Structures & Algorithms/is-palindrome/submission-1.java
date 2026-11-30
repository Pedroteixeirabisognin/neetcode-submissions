class Solution {
    public boolean isPalindrome(String s) {
        char[] chars = new char[s.length()];
        int index = 0;
        for(int i = 0; i < s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                chars[index] = s.charAt(i);
                index++;
            }
        }
        int left = 0;
        int right = index - 1;

        boolean isPalindrome = true;
        while(left < right){

            if(Character.toLowerCase(chars[left]) == Character.toLowerCase(chars[right])){
                isPalindrome = true;
            }
            else{
                return false;
            }

            left++;
            right--;

        }
        
        return isPalindrome;
    }
}
