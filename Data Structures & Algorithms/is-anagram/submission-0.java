class Solution {
    public boolean isAnagram(String s, String t) {
        Map<Character,Integer> map = new HashMap<>();
        int n = s.length();
        if (n != t.length())
        {
            return false;
        }
        for(int i = 0; i<n ; i++)
        {
            char key = s.charAt(i);
            map.put( key,map.getOrDefault(key, 0) + 1);
        }
        for (int i =0 ; i< n; i++)
        {
            char key = t.charAt(i);
            if (map.getOrDefault(key,0) ==0)
            {
                return false;
            }
            map.put(key ,map.get(key)-1);
        }
        return true;
    }
}
