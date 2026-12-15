class Points {
    private int x;
    private int y;

    Points(int val1, int val2) {
        this.x = val1;
        this.y = val2;
    } 
}

class Solution {
    
    public int[][] kClosest(int[][] points, int k) {
        Queue<Points> minHeap = new PriorityQueue<Points>(
            Comparator.comparingDouble(e -> Math.sqrt(Math.pow(e.x, 2) + Math.pow(e.y, 2))));
        for(int i = 0; i < points.length; i++) {
            Points p = new Points(points[i][0], points[i][1]);
            minHeap.offer(p);
        }
        int[][] res = new int[k][2];
        int ind = 0;
        while(k-- > 0) {
            Points p = minHeap.poll();
            res[ind][0] = p.x;
            res[ind][1] = p.y;
            ind++;
        }

        return res;
    }
}
