class Solution {
    public int maxProductDifference(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        int s=nums[0];
        int ss=nums[1];
        int ls=nums[n-2];
        int lss=nums[n-1];

        return (ls*lss)-(s*ss);
    }
}