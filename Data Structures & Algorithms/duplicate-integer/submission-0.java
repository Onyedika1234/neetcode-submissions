class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean isFound = false;
        for(int i = 0; i < nums.length; i++) {
            int index = i;
            int selectedNumber = nums[i];
            for(int j = 0 ; j < nums.length; j++){
                if(j != index && nums[j] == nums[i]) {
                    isFound = true;
                    break;
                }
            }
        }
        return isFound;
    }
}