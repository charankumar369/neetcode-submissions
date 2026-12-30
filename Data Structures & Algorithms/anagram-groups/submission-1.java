class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> res = new HashMap<>();
        for ( int i = 0; i < strs.length; i++)
        {
            int[] count = new int[26];
            char [] c = strs[i].toCharArray();
            for (int j =0 ; j < c.length ; j++)
            {
                count[c[j]-'a']++;
            }
            String freqCode = Arrays.toString(count);
            res.putIfAbsent(freqCode,new ArrayList<>());
            res.get(freqCode).add(strs[i]);
        }
        return new ArrayList<>(res.values());
    }
}
