class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        List<Integer> res = new ArrayList<>();
        int[] dup = new int[n+1];
        for(int num : nums){
            dup[num]++;
        }
        for(int i=1;i<=n;i++){
            if(dup[i] == 0) res.add(i);
        }
        return res;
    }
}