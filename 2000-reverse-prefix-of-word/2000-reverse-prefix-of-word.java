class Solution {

    public String reversePrefix(String word, char ch) {
        int i = word.indexOf(ch);
        if(i == -1) return word;
        char[] chars = word.toCharArray();
        int left = 0, right = i;
        while(left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left ++;
            right --;
        }
        return new String(chars);
    }
}