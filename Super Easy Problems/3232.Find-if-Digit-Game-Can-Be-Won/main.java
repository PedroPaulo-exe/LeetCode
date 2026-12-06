class Solution {
    public boolean canAliceWin(int[] nums) {
        int sum1 = 0, sum2 = 0;
        for (int i = 0; i<nums.length; i++){
            int sum2length = nums[i];
            int digitos = 0;
            while (sum2length != 0){
                digitos++;
                sum2length /= 10;
            }
            if (digitos >1) sum2 += nums[i];
            else sum1 += nums[i];
        }
        return sum1 != sum2;
    }
}
