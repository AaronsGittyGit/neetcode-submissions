class NumArray {
    int[] array;
    public NumArray(int[] nums) {
        array = nums;
    }
    
    public int sumRange(int left, int right) {

        
        if (left > right) {
            return 0;
        }

        int total = 0;
        while (left <= right) {
            total = total + array[left];
            left++;
        }

        return total;

    }
}

/**
 * Your NumArray object will be instantiated and called as such:
 * NumArray obj = new NumArray(nums);
 * int param_1 = obj.sumRange(left,right);
 */