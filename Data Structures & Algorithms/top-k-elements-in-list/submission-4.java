class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));

        for (int key : map.keySet()) {
            pq.add(key);
        }

        int[] result = new int[k];

        for (int j = 0; j < k; j++) {
            result[j] = pq.poll();
        } 

        return result;
    }
}

/*
In this problem i have use an HashMap and Max Heap Proirity queue.
HashMap to store all the element and the occurence of the each element; 
then i have use the proritity queue to sort the the eleement according to 
the occurence of the element(in descending order). 
and use an  integer array to store the top most element until the Kth position.
*/
