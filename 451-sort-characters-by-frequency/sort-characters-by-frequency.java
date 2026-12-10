class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Character> heap=new PriorityQueue<>((a,b)->{
            return Integer.compare(map.get(b),map.get(a));
        });
        for(char ch:map.keySet()){
            heap.add(ch);

        }
        StringBuilder sb=new StringBuilder();
        while(!heap.isEmpty()){
            char ch=heap.poll();
            int freq=map.get(ch);
            for(int j=0;j<freq;j++){
            sb.append(ch);
        }
        }

        return sb.toString();

        
    }
}