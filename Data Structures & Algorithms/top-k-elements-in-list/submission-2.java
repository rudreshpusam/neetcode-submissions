class Solution {
    public int[] topKFrequent(int[] nums, int k) 
    {
         Map<Integer, Integer> frequency = new HashMap<>();

        // Step 1: Count frequency
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (frequency.containsKey(num)) {
                frequency.put(num, frequency.get(num) + 1);
            } 
            else {
                frequency.put(num, 1);
            }
        }

        // Step 2: Create Max Heap
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> frequency.get(b) - frequency.get(a)
        );
        /*
        PriorityQueue<Integer> pq = new PriorityQueue<>(
        (a, b) -> frequency.get(b) - frequency.get(a)
        ); 
         for highest frequency  we use : (a, b) -> frequency.get(b) - frequency.get(a)
        */

        // Step 3: Add elements into PriorityQueue
        for (int num : frequency.keySet()) {
            pq.add(num);
        }

        // Step 4: Store top K elements
        int[] result = new int[k];

        for (int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }

        return result;   
    }
}
