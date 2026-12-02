class Solution {
    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        for (int key : freq.keySet()) {
            minHeap.offer(key);
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(freq.get(a), freq.get(b)));

            if (minHeap.size() > k) minHeap.poll();

        while (!minHeap.isEmpty()) {
            res[i++] = minHeap.poll();
        }
    }

        int[] res = new int[minHeap.size()];
        int i = 0;

        return res;
}