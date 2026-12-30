class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        Map<Integer, Integer> count = new HashMap<>();
        for (int i:nums)
        {
            count.put(i,count.getOrDefault(i,0)+1);
        }
        List<Integer>[] freq = new List[nums.length+1];
        for ( int i=0 ; i<freq.length ;i++)
        {
            freq[i]=new ArrayList<>();
        }
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            freq[entry.getValue()].add(entry.getKey());
        }
        int [] res = new int [k];
        int i =0;
        for( int j = nums.length ; j >0 && i<k ; j-- )
        {
            for(int n : freq[j])
            {
                res[i++]=n;
                if(i==k)
                {
                    break;
                }
            }
        }
        return res;
    }
}
