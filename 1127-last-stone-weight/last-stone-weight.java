class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap=new PriorityQueue<>(Collections.reverseOrder());
        for(int num:stones){
            heap.add(num);
        }
        while(heap.size()>1){
            int first=heap.poll();
            int secound=heap.poll();
            if(first!=secound){
                int difference=first-secound;
                heap.add(difference);
            }
        }
        return heap.isEmpty()?0:heap.peek();
    }
}