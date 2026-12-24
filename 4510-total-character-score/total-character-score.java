class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(int x=0;x<word.length();x++)
        {
            char c=word.charAt(x);
            map.put(c,map.getOrDefault(c,0)+1);
        }
        int count=0;
        for(int x=0;x<chars.length();x++)
        {
            char c=chars.charAt(x);
            if(map.containsKey(c))
                count+=Math.min(limits[x],map.get(c));
        }
        return count;
    }
}