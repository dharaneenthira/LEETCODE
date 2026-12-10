class Solution {
    public int minStoneSum(int[] piles, int k) {
        PriorityQueue<Integer> heap=new PriorityQueue<>(Collections.reverseOrder());
        for(int pile:piles){
            heap.add(pile);
        }
        while(k>0){
            int top=heap.poll();
            int rem=top-(top / 2);

            heap.add(rem);
            k--;
        }
        int sum=0;
        while(!heap.isEmpty()){
            sum+=heap.poll();
        }
        return sum;

        
    }
}