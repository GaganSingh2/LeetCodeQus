class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int freq[] = new int[26];
        for(int i=0; i<word.length(); i++){
            char ch = word.charAt(i);
            freq[ch-'a']++;
        }

        int totalCnt = 0;
        for(int i=0; i<limits.length; i++){
            char ch = chars.charAt(i);
            int currIdx = (char)(ch - '0')-49; //to find the correct character index in freq array 
            if(limits[i]>freq[currIdx]){
                totalCnt += freq[currIdx];
            }
            else if(limits[i]<freq[currIdx]){
                totalCnt += limits[i];
            }
            else{
                totalCnt += limits[i];
            }
        }
        return totalCnt;
    }
}