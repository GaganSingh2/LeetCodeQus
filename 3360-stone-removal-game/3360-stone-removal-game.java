class Solution {
    public boolean canAliceWin(int n) {
        if(n < 9){
            return false;
        }
        int stones  = 10;
        int turn = 0;
        while(n > 0){
            if(n >= stones){
                n -= stones;
                turn++;
                stones--;
            }
            else{
                if(turn % 2 != 0){
                    return true;
                }
                else {
                    return false;
                }
            }
        }
        if(turn % 2 != 0){
            return true;
        }
        return false;
    }
}