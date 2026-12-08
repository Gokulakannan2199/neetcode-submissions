class Solution {
    public int findKthLargest(int[] nums, int k) {
        Queue<Integer> minHeap = new PriorityQueue<>(k);
        for(int i : nums){
            if(minHeap.size() == k) {
                if(i < minHeap.peek()) continue;
                minHeap.poll();
            }
            minHeap.offer(i);
        }  
        return minHeap.poll();
    }
}
