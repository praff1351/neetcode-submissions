class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        subsets2(0,nums, new ArrayList<>(), result);
        return result;
    }

    private void subsets2(int index, int[] nums, List<Integer> current, List<List<Integer>> result){
        //Base case:
        if(index==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }

        //choice 1(pick):
        current.add(nums[index]);
        subsets2(index + 1, nums, current, result);

        //choice 2(not pick):
        current.remove(current.size()-1);
        subsets2(index+1, nums, current, result);
    }
}
