class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(String word:words){
            map.put(word,map.getOrDefault(word,0)+1);
        }
        PriorityQueue<String> heap=new PriorityQueue<>((a,b)->{
            if(!map.get(a).equals(map.get(b))){
                return Integer.compare(map.get(a),map.get(b));
            }
            return b.compareTo(a);
        });
        for(String word:map.keySet()){
            heap.add(word);
            if(heap.size()>k){
                heap.poll();
            }
        }
        String[] result=new String[k];
        for(int i=k-1;i>=0;i--){
            result[i]=heap.poll();
        }
        
        return Arrays.asList(result);
        

        
    }
}