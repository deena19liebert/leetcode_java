class Solution {
    public String reverseWords(String s) {
        char[] characters = s.toCharArray();
        int start = 0;

        for (int i = 0; i <= characters.length; i++) {
            if (i == characters.length || characters[i] == ' ') {
                reverse(characters, start, i - 1);
                start = i + 1;
            }
        }

        return new String(characters);
    }

    private void reverse(char[] characters, int left, int right) {
        while (left < right) {
            char temporary = characters[left];
            characters[left] = characters[right];
            characters[right] = temporary;
            left++;
            right--;
        }
    }
}