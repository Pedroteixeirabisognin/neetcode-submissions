class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            int diference = target - nums[i];

            if(map.containsKey(diference)){
                return new int[]{map.get(diference), i};
            }

            map.put(nums[i], i);
        }

        return new int[]{};
    }
}
