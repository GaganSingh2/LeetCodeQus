class Solution {
    public int findMirrorException(int[] nums) {
        
        boolean flag[] = new boolean[101];
        for(int i=0; i<nums.length; i++){
            flag[nums[i]-0] = true;
        }

        for(int i=0; i<nums.length; i++){
            int temp = nums[i], currVal = 0, cnt = 1;
            while(temp > 0){
                int digit = temp % 10;
                currVal = currVal * cnt + digit;
                cnt *= 10;
                temp /= 10;
            }
           
            if(flag[currVal] == false){
                return nums[i];
            }
        }
        return -1;
    }
}