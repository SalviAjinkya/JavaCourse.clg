public class leet26 {
    class Solution {
        public int removeDuplicates(int[] nums) {
            int[] ans = new int[nums.length];
            int j = 0;
            int k = 1;
            int m = 1;
            ans[0] = nums[0];
            for(int i = j; i < nums.length - 1; i++){
                if(nums[i] != nums[i+1]){
                    ans[k] = nums[i+1];
                    k++;
                } else {
                    ans[nums.length-m] = nums[i+1];
                    m++;
                }
            }
            for(int i = 0; i < nums.length; i++) nums[i] = ans[i];
            return k;
        }
    }
}
