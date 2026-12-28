class Solution {

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        long ans = 0;
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            sum += i - last[c];
            ans += sum;
            System.out.println(sum);
            System.out.println(ans);
            last[c] = i;
        }
        return ans;
    }
}