class Solution {
    public int removeDuplicates(int[] nums) {
        
        int k = 0;
        
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> arrayList = new ArrayList<>();



        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], nums[i]);
                arrayList.add(nums[i]);
                k++;
            } 
        }

         for (int i = 0; i < arrayList.size(); i++) {
            nums[i] = arrayList.get(i);
         }
        


        return k;

    }
}