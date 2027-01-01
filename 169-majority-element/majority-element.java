class Solution {
    public int majorityElement(int[] nums) {
        int count=1,max=nums[0];
        for(int x=1;x<nums.length;x++)
        {
            if(nums[x]==max)
            {
                count++;
            }
            else
            {
                count--;
                if(count==0)
                   { max=nums[x];count=1;}
            }
        }
        return max;
    }
}