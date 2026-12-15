class KthLargest {
    private Queue<Integer> minHeap;
    private int capacity;

    public KthLargest(int k, int[] nums) {
        this.minHeap = new PriorityQueue<>();
        this.capacity = k;
        for(int i : nums) {
            if(minHeap.size() == this.capacity) {
                if(i < minHeap.peek()) continue;
                minHeap.poll(); 
            }
            minHeap.offer(i);
        }
    }
    
    public int add(int val) {
        if(minHeap.size() == this.capacity) {
            if(val < minHeap.peek()) return minHeap.peek();
            minHeap.poll(); 
        }
        minHeap.offer(val);
        return minHeap.peek();
    }
}
