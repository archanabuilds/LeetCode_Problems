class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hm = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
        {
            hm.put(nums[i],i);
        }
        for(int i = 0; i < operations.length; i++)
        { 
                int oldV = operations[i][0];
                int newV = operations[i][1];

                int index = hm.get(oldV);

                nums[index] = newV;

                hm.remove(oldV);
                hm.put(newV,index);
        }

      return nums;        
    }
}