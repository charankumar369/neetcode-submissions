class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int [] pp = new int[n];
        int [] sp = new int[n];
        pp[0]=1;
        sp[n-1]=1;
        for ( int i=1 ; i< n; i++)
        {
            pp[i] = pp[i-1]*nums[i-1];
            sp[n-i-1]=sp[n-i]*nums[n-i];
        }
        int [] res = new int[n];
        for ( int i = 0; i<n ; i++)
        {
            res[i] = sp[i]*pp[i];
        }
        return res;
    }
}  
