class Solution {
    public int findDuplicate(int[] nums) {
        Set<Integer> numsSet = new HashSet();
        for(Integer i: nums){
            if (numsSet.contains(i))
                return i;
            else
                numsSet.add(i);
        }
        return -1;
    }
}
