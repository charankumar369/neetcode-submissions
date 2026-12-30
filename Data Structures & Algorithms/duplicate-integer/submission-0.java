class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        for ( int i=0 ; i<n ; i++)
        {
            if(map.get(nums[i])!=null)
            {
                return true;
            }
            map.put(nums[i],1);
        }
        return false;
    }
}