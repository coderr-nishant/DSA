class Solution {
    public int isPrefixOfWord(String sentence, String searchWord) {
        String[] words = sentence.split(" "); // forms an array
        for (int i = 0; i < words.length; i++) {
            if (words[i].startsWith(searchWord)) { //checks whether the string starts with the searchWord
                return i + 1;
            }
        }
        return -1;
    }
}