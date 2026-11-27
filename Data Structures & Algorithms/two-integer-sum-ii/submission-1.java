class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0, p = numbers.length - 1;
        while (i != p) {
            int a = numbers[i] + numbers[p];
            if (a > target) {
                p--;
            }else if(a < target){
                i++;
            }
            else{
                return new int[]{i + 1, p + 1};
            }
        }

        return new int[] {-1, -1};
    }
}
