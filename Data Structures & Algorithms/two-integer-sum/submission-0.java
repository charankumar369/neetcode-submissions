class Solution {
    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        Map<Integer,Integer> map = new HashMap<>();

        for (int i =0 ;i<n;i++)
        {
            int val = nums[i];
            int diff = target -val ;
            if(map.containsKey(diff))
            {
                return new int [] {map.get(diff),i};
            }
            map.put(val,i);
        }
        return new int[] {};
    }
}
