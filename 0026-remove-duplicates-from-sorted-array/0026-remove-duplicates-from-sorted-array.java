import java.util.ArrayList;

class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer> sortedArr = new ArrayList<>();

        for (int i = 0; i < nums.length; i++) {
            if (!sortedArr.contains(nums[i])) {
                sortedArr.add(nums[i]);
            }
        }
        for (int i = 0; i < sortedArr.size(); i++) {
            nums[i] = sortedArr.get(i);
        }
        return sortedArr.size();
    }
}