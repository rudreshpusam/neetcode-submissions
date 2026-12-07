class Solution {
    public int[] topKFrequent(int[] nums, int k) 
    {
         Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        // 2. Bucket by frequency: index = frequency
        List<Integer>[] buckets = new List[nums.length + 1];
        for (int key : count.keySet()) {
            int freq = count.get(key);
            if (buckets[freq] == null) buckets[freq] = new ArrayList<>();
            buckets[freq].add(key);
        }

        // 3. Collect from highest frequency down
        int[] result = new int[k];
        int idx = 0;
        for (int f = buckets.length - 1; f > 0 && idx < k; f--) {
            if (buckets[f] == null) continue;
            for (int num : buckets[f]) {
                result[idx++] = num;
                if (idx == k) break;
            }
        }
        return result;   
    }
}
