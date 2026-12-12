class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        HashSet<Character> hs=new HashSet<>();
        int cnt=0;
        for(int i=0;i<jewels.length();i++){
            hs.add(jewels.charAt(i));
        }
        for(int i=0;i<stones.length();i++){
            if(hs.contains(stones.charAt(i))){
                cnt++;
            }
        }
        return cnt;
        
    }
}