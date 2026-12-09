class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<Integer> minheap=new PriorityQueue<>((a,b)->map.get(a)-map.get(b));
        for(int key:map.keySet()){
            minheap.add(key);
            if(minheap.size()>k){
                minheap.poll();
            }
        }
        int[] result=new int[k];
        for(int i=0;i<k;i++){{
            result[i]=minheap.poll();
        }

        }
        return result;
        
        
    }
            
}