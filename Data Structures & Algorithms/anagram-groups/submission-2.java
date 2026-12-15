class Solution {
    public List<List<String>> groupAnagrams(String[] strs) 
    {
        HashMap<String, List> map = new HashMap<>();

        for(String s : strs)
        {
            int []count = new int[26];

            for(char c : s.toCharArray())
            {
                count[c - 'a'] ++;
            }

            StringBuilder sb = new StringBuilder();

            for(int i : count)
            {
                sb.append("#");
                sb.append(i);
            }

            String key = sb.toString();

            if(!map.containsKey(key)) map.put(key, new ArrayList<String>());

            map.get(key).add(s);
        }    

        return new ArrayList(map.values());
    }
}


/*
In this problem i have use an hashMap to store the sorted String value using the count Array and by adding the "#" after each element or value and using count array i have added all the string to a list in the hashMap having same value of the count Array.
*/
