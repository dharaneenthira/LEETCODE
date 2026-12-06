class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character,Integer> rmap=new HashMap<>();
        HashMap<Character,Integer> mmap=new HashMap<>();
        for(int i=0;i<ransomNote.length();i++){
            rmap.put(ransomNote.charAt(i),rmap.getOrDefault(ransomNote.charAt(i),0)+1);
        }
        for(int i=0;i<magazine.length();i++){
            mmap.put(magazine.charAt(i),mmap.getOrDefault(magazine.charAt(i),0)+1);
        }
        for(int i=0;i<ransomNote.length();i++){
            char ch=ransomNote.charAt(i);
            if(mmap.getOrDefault(ch,0)<rmap.get(ch)){
                return false;
            }
        }
        return true;
    }
}