class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        int ans = 0;
        for(int i = 0; i < nums.length; i++){
            int c = 1;
            if(!set.contains(nums[i] - 1)){
                while(set.contains(nums[i] + c)){
                    c++;
                }
            }
            ans = (int)Math.max(ans, c);
            c = 0;
        }
        return ans;
    }
}
