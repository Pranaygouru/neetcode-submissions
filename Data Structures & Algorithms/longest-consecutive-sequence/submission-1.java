class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> hset = new HashSet<>();
        for(int i: nums)
        hset.add(i);
        int longest = 0;

        for(int j = 0;j < nums.length; j++)
        {
          if(!hset.contains(nums[j] - 1))
          {
            int length = 1;
            while(hset.contains(nums[j]+length))
            length++;
            longest = Math.max(longest, length);
          }
        }
        return longest;
    }
}
