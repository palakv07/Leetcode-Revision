class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> list = new HashSet<>();
        int max = 0;
        int l = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            while(list.contains(ch)){
                list.remove(s.charAt(l));
                l++;
            }
            list.add(ch);            
            int currlen = i - l +1;
            max = Math.max(max,currlen);
            
        }
        return max;
    }
}