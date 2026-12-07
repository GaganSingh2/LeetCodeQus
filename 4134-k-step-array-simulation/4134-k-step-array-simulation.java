class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int currUpdate = 0;
        while(k > 0){
            int updatedArr[] = nums.clone();
            if(nums[0]<=nums[1]){
                updatedArr[0] = nums[0]-1;
            }
            for(int i=1; i<nums.length-1; i++){
                if(nums[i]>nums[i-1] && nums[i]<=nums[i+1]){
                    updatedArr[i] = nums[i];
                }
                else if(nums[i]>nums[i-1]){
                    updatedArr[i] = nums[i]+1;
                }
                else if(nums[i]<=nums[i+1]){
                    updatedArr[i] = nums[i]-1;
                }
            }
            if(nums[nums.length-1]>nums[nums.length-2]){
                updatedArr[nums.length-1] = nums[nums.length-1]+1;
            }
            k--;
            nums = updatedArr;
        }
        return nums;
    }
}