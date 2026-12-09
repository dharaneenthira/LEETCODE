class Solution {
    public List<Integer> majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer> result=new ArrayList<>();
        int max=nums.length/3;
        for(int key:map.keySet()){
            if(map.get(key)>max){
                result.add(key);

            }
            

        }
        return result;
    }
}