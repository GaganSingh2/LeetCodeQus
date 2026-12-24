class Solution {
    public int countCharacters(String[] words, String chars) {
        int freq[] = new int[26];
        for(int i=0; i<chars.length(); i++){
            char ch = chars.charAt(i);
            freq[ch - 'a']++;
        }

        int totalLength = 0;
        for(int i=0; i<words.length; i++){
            int tempFreq[] = new int[26];
            for(int j=0; j<words[i].length(); j++){
                char ch = words[i].charAt(j);
                tempFreq[ch - 'a']++;
            }

            boolean flag = false;
            for(int k=0; k<tempFreq.length; k++){
                
                if(tempFreq[k]>0){
                    if(freq[k] == 0){
                        flag = false;
                        break;
                    }
                    else if(tempFreq[k]>freq[k]){
                        flag = false;
                        break;
                    }
                    else{ // if(tempFreq[k]<=freq[k])
                        flag = true;
                    }
                }
            }
            if(flag){
                totalLength += words[i].length();
            }
        }
        return totalLength;
    }
}