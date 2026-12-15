class Solution {
    
    public int[][] kClosest(int[][] points, int k) {
        Queue<int[]> maxHeap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0] * b[0] + b[1] * b[1], a[0] * a[0] + a[1] * a[1]));
        for(int[] point : points) {
            maxHeap.offer(point);
            if(maxHeap.size() > k) maxHeap.poll();
        }
        int[][] res = new int[k][2];
        int ind = 0;
        while(k-- > 0) res[ind++] = maxHeap.poll();

        return res;
    }
}
