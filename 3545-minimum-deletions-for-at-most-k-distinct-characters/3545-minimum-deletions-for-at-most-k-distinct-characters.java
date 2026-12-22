class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        int cntDistinctChars = 0;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            freq[ch-'a']++;
            if(freq[(int)(ch-'a')] == 1){
                cntDistinctChars++;
            }
        }
        int minCnt = 0;
        if(cntDistinctChars == k){
            return 0;
        }
        else if(cntDistinctChars <= k){
            return 0;
        }
        else{
            Arrays.sort(freq);
            int idx = 0;
            // System.out.println("hi");
            while(true){
                if(freq[idx] >= 1){
                    minCnt += freq[idx];
                    cntDistinctChars--;
                }
                if(cntDistinctChars == k){
                    break;
                }
                idx++;
            }
        }
        return minCnt;
    }
}