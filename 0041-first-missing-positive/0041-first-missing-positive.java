class Solution {
    public int firstMissingPositive(int[] nums) {
      HashSet<Integer> set = new HashSet<>();
      int ans = 1;
      for(int i:nums){
        if(i > 0){
            set.add(i);
        }
      }  
      while(set.contains(ans)){
        ans++;
      }
      return ans;  
    }
}