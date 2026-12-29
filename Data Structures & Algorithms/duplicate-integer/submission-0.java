class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> st = new HashSet<Integer>();
        for(int num: nums){
            st.add(num);
        }
        return st.size() != nums.length;
    }
}