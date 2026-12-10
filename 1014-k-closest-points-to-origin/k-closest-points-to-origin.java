class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> heap=new PriorityQueue<>((a,b)->Integer.compare(b[0]*b[0]+b[1]*b[1],a[0]*a[0]+a[1]*a[1]));
        for(int[] point:points){
            int first=point[0];
            int secound=point[1];
            int distance=first*first+secound*secound;
            if(heap.size()<k){
                heap.add(point);
            }
            else{
                int[] top=heap.peek();
                int topd=top[0]*top[0]+top[1]*top[1];
                if(topd>distance){
                    heap.poll();
                    heap.add(point);
                }
            }

        }
        int[][] result=new int[k][2];
        for(int i=0;i<k;i++){
            result[i]=heap.poll();

        }
        return result;
    }
}