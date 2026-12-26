class Solution {
    public boolean isPrefixString(String s, String[] words) {

        int k = words.length;
        StringBuilder temp = new StringBuilder("");
        for(int i=0; i<k; i++){
            temp.append(words[i]);
            if(temp.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}