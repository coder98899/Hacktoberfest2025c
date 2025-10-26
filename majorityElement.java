class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        int n  = nums.length;
        HashMap<Integer,Integer> Map = new HashMap<>();
        for(int i = 0; i<n; i++){
            Map.put(nums[i], Map.getOrDefault(nums[i],0) + 1);
            if(Map.get(nums[i])>n/3 && !list.contains(nums[i])){
                list.add(nums[i]);
            }
        }
        return list;
        
    }
}
