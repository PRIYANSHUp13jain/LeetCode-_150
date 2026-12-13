class Solution {
    public int removeDuplicates(int[] nums) {
        LinkedHashSet<Integer> set=new LinkedHashSet<>();
        for(int i:nums){
            set.add(i);
        }
        int i=0;
        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            nums[i]= iterator.next();
            i++;
        }
        return set.size();
    }
}
