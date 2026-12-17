class Solution {
    public String replaceDigits(String s) {
        if(s.length() == 1){
            return s;
        }
        StringBuilder sb = new StringBuilder("");
        for(int i=0; i<s.length(); i+=2){
            sb.append(s.charAt(i));
            if(i+1<s.length()){
                char curr = (char)(s.charAt(i) + s.charAt(i+1) - '0');
                sb.append(curr);
            }
            
        }
        return sb.toString();
    }
}