class Solution {
    public double findMaxAverage(int[] nums, int k) {
        
        int n = nums.length;
        int i =0;
        int sum =0;
        int maxSum =  Integer.MIN_VALUE;
        int maxAvg =0;

        for(int j=0 ; j<n ;j++){
            sum = sum + nums[j];

            if(j-i+1 == k){
                maxSum = Math.max(maxSum , sum);
                sum = sum -nums[i];
                i++;
            }
        }
        return (double) maxSum / k;
    }
}