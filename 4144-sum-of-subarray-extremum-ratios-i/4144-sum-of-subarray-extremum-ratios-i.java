class Solution {
    public double extremumRatioSum(int[] nums) {
        if(nums.length == 1){
            return nums[0]/nums[0];
        }

        double totalSum = 0.0;
        for(int i=0; i<nums.length; i++){
            Double max = Double.MIN_VALUE;
            Double min = Double.MAX_VALUE;
            for(int j=i; j<nums.length; j++){
                max = Math.max(max, nums[j]);
                min = Math.min(min, nums[j]);
                totalSum += max / min;
            }
        }
        return totalSum;
    }
}