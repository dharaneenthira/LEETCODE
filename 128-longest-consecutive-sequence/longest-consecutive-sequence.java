class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        Set<Integer> set=new HashSet<>();

        for(int num:nums){
            set.add(num);
        }
        int maxl=1;
        for(int num:set){
            if(!set.contains(num-1)){
                int setnum=num;
                int maxc=1;
                while(set.contains(setnum+1)){
                    setnum++;
                    maxc++;
                }
                maxl=Math.max(maxl,maxc);
            }
        }
        return maxl; 
    }
}