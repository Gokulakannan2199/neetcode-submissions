class Solution {
    public int lastStoneWeight(int[] stones) {
        Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        for(int num : stones) {
            maxHeap.offer(num);
        }
        while(maxHeap.size() > 1) {
            int x = maxHeap.poll();
            int y = maxHeap.poll();
            maxHeap.offer(x - y);
        }

        return maxHeap.size() == 1 ? maxHeap.poll() : 0;
    }
}
