//Given an integer array nums and an integer val, remove all occurrences of val in nums in-place. The order of the elements may be changed. Then return the number of elements in nums which are not equal to val.
class Solution {

    public int removeElement(int[] nums, int val) {
        int i=-1;
        int j=0;
        while(j<nums.length){
            if(nums[j]!=val){
                i++;
                nums[i]=nums[j];
                j++;
            }else{
                j++;
            }
        }
        return i+1;
    }
}